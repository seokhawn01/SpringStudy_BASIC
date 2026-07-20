package com.example.study.order;

import com.example.study.discount.DiscountPolicy;
import com.example.study.member.Member;
import com.example.study.member.MemberRepository;
import com.example.study.member.MemoryMemberRepository;

public class OrderServiceImpl implements OrderService{

    private final MemberRepository memberRepository;

    public OrderServiceImpl(MemberRepository memberRepository, DiscountPolicy discountPolicy) {
        this.memberRepository = memberRepository;
        this.discountPolicy = discountPolicy;
    }

    private final DiscountPolicy discountPolicy;



    // private DiscountPolicy discountPolicy;
    // **그런데 구현체가 없는데 어떻게 코드를 실행할 수 있을까?

    @Override
    public Order createOrder(Long memberId, String itemName, int itemPrice) {
        Member member = memberRepository.findById(memberId);
        /** 컴파일시에는 .findById매서드가 MemberRepository에서 사용되서
         *  헷갈릴 수 있지만 컴파일시에만 사용되는거고, 빌드 시에는 정상적으로 MemberRepository의
         *  구현체인 MemoryMemberRepository의 메서드가 사용된다
        **/
        int discountPrice = discountPolicy.discount(member,itemPrice);
        return new Order(memberId,itemName,itemPrice,discountPrice);
    }
}
