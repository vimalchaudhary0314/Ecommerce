package com.vimal.ecom.services.customer.wishlist;

import java.util.List;

import com.vimal.ecom.dto.WishlistDto;

public interface WishlistService {
	WishlistDto addProductToWishlist( WishlistDto wishlistDto);
	
	List<WishlistDto> getWishlistByUserId(Long userId);
}
