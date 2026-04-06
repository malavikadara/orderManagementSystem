package com.orderManagement.system.service;

import com.orderManagement.system.DTO.OrderDTO;
import com.orderManagement.system.DTO.OrderItemDTO;
import com.orderManagement.system.DTO.OrderItemRequestDTO;
import com.orderManagement.system.DTO.OrderRequestDTO;
import com.orderManagement.system.Enum.OrderStatus;
import com.orderManagement.system.entity.Order;
import com.orderManagement.system.entity.OrderItems;
import com.orderManagement.system.entity.Product;
import com.orderManagement.system.exception.OrderException;
import com.orderManagement.system.exception.ProductException;
import com.orderManagement.system.repo.OrderRepo;
import com.orderManagement.system.repo.ProductRepo;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@Slf4j
public class OrderService {
    private final OrderRepo orderRepo;
    private final ProductRepo productRepo;

    public OrderService(OrderRepo orderRepo, ProductRepo productRepo) {
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
    }
    public OrderDTO createOrder(OrderRequestDTO request) {

        Order order = new Order();
        order.setCustomerName(request.getCustomerName());
        order.setPayment(request.getPayment());
        order.setPaymentInterface(request.getPaymentInterface());

        List<OrderItems> orderItems = new ArrayList<>();

        double total = 0;
        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new OrderException("Order items cannot be empty");
        }
        for (OrderItemRequestDTO dto : request.getItems()) {

            Product product = productRepo.findById(dto.getProductId())
                    .orElseThrow(() -> new ProductException("Product not found"));

            if (product.getQuantity() < dto.getQuantity()) {
                throw new ProductException("Insufficient stock");
            }

            product.setQuantity(product.getQuantity() - dto.getQuantity());
            productRepo.save(product);

            OrderItems item = new OrderItems();
            item.setProduct(product);
            item.setQuantity(dto.getQuantity());
            item.setPrice(product.getPrice());
            item.setOrder(order);

            total += product.getPrice() * dto.getQuantity();

            orderItems.add(item);
        }

        order.setOrderItems(orderItems);
        order.setTotalAmount(total);
        order.setStatus(OrderStatus.CREATED);
        order.setCreated_at(LocalDateTime.now());

        orderRepo.save(order);
        return mapToDto(order);
    }

    private OrderDTO mapToDto(Order order) {
        List<OrderItemDTO> items = order.getOrderItems().stream()
                .map(item -> new OrderItemDTO(
                        item.getProduct().getProductId(),
                        item.getProduct().getName(),
                        item.getQuantity(),
                        item.getPrice()
                ))
                .toList();

        return new OrderDTO(
                order.getOrderId(),
                order.getCustomerName(),
                order.getTotalAmount(),
                items
        );
    }

    public OrderDTO getOrderId(Long id)
    {
        Order order=orderRepo.findById(id).orElseThrow(() -> new OrderException("Order id " + id + " not found"));
        return mapToDto(order);

    }
    public OrderDTO updateOrderStatus(Long id, OrderStatus status)
    {
        Order order = orderRepo.findById(id).orElseThrow(() -> new OrderException("Order id " + id + " not found"));;
        order.setStatus(status);
        orderRepo.save(order);
        return mapToDto(order);


    }
    public List<OrderDTO> getOrders(OrderStatus status) {

        List<Order> orders;

        if (status != null) {
            orders = orderRepo.findByStatus(status);
        } else {
            orders = orderRepo.findAll();
        }
        return orders.stream()
                .map(this::mapToDto)
                .toList();
    }




}
