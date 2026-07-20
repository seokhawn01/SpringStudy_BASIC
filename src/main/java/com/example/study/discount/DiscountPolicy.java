package com.example.study.discount;

import com.example.study.member.Member;

public interface DiscountPolicy {
    /**
     * @return 할인 대상 금액
     */
    public int discount(Member member,int price);
}
