package com.orderManagement.system.controller;
import com.orderManagement.system.DTO.OrderDTO;
import com.orderManagement.system.DTO.OrderRequestDTO;
import com.orderManagement.system.Enum.OrderStatus;
import com.orderManagement.system.entity.Order;
import com.orderManagement.system.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class Ordercontroller {
    private final OrderService service;

    public Ordercontroller(OrderService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public OrderDTO createOrder(@RequestBody OrderRequestDTO order)
    {

        return service.createOrder(order);
    }
    @GetMapping("/{id}/details")
    public OrderDTO getOrderDetailsById(@PathVariable Long id) {

        return service.getOrderId(id);
    }
@PutMapping("/{id}/status")
public OrderDTO updateOrderByStatus(@PathVariable Long id,  @RequestParam OrderStatus status)
{
    return service.updateOrderStatus(id,status);
}
@GetMapping()
public List<OrderDTO> getAllDetails(@RequestParam(required = false) OrderStatus status)
{
    return service.getOrders(status);
}

}


