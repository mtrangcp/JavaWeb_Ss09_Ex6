package com.btvn.ex6.service;

import com.btvn.ex6.model.OrderDto;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    public void saveOrder(OrderDto order) {

        System.out.println("--- ĐƠN HÀNG MỚI ĐÃ ĐƯỢC LƯU ---");
        System.out.println("Khách hàng: " + order.getFullName());
        System.out.println("Email: " + order.getEmail());
        System.out.println("Voucher: " + order.getVoucherCode());
        System.out.println("Phương thức: " + order.getPaymentMethod());
        System.out.println("----------------------------------");
    }
}
