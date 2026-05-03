package com.vimal.ecom.services.admin.coupon;

import java.util.List;

import com.vimal.ecom.model.Coupon;

public interface AdminCouponService {
	Coupon createCoupon(Coupon coupon);
	List<Coupon> getAllCoupon();
}
