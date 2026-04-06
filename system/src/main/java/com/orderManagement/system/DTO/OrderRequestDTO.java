package com.orderManagement.system.DTO;

import com.orderManagement.system.Enum.Payment;
import com.orderManagement.system.Enum.PaymentInterface;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequestDTO {
    private String customerName;
    private Payment payment;
    private PaymentInterface paymentInterface;

    private List<OrderItemRequestDTO> items;
}
