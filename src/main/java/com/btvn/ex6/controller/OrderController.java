package com.btvn.ex6.controller;

import com.btvn.ex6.model.OrderDto;
import com.btvn.ex6.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@SessionAttributes("orderDto")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @ModelAttribute("orderDto")
    public OrderDto setupForm() {
        return new OrderDto();
    }

    @GetMapping("/step1")
    public String step1() {
        return "step1";
    }

    @PostMapping("/step2")
    public String step2(@ModelAttribute("orderDto") OrderDto orderDto) {
        return "step2";
    }

    @PostMapping("/step3")
    public String step3(@ModelAttribute("orderDto") OrderDto orderDto) {
        return "step3";
    }

    @PostMapping("/checkout")
    public String checkout(@ModelAttribute("orderDto") OrderDto orderDto,
                           SessionStatus sessionStatus) {

        orderService.saveOrder(orderDto);
        sessionStatus.setComplete();

        return "redirect:/success";
    }
}
