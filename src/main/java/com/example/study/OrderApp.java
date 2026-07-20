package com.example.study;

import com.example.study.member.Grade;
import com.example.study.member.Member;
import com.example.study.member.MemberService;
import com.example.study.member.MemberServiceImpl;
import com.example.study.order.Order;
import com.example.study.order.OrderService;
import com.example.study.order.OrderServiceImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class OrderApp {
        public static void main(String[] args) {


//            AppConfig appConfig = new AppConfig();
//            MemberService memberService = appConfig.memberService();
//            OrderService orderService = appConfig.orderService();
            ApplicationContext applicationContext = new AnnotationConfigApplicationContext(AppConfig.class);
            MemberService memberService = applicationContext.getBean("memberService",MemberService.class);
            OrderService orderService = applicationContext.getBean("orderService",OrderService.class);

            long memberId = 1L;
            Member member = new Member(memberId, "memberA", Grade.VIP);
            memberService.join(member);
            Order order = orderService.createOrder(memberId, "itemA", 10000);
            System.out.println("order = " + order);
        }
    }
