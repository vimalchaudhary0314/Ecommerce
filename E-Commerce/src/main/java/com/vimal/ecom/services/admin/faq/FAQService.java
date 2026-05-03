package com.vimal.ecom.services.admin.faq;

import com.vimal.ecom.dto.FAQDto;

public interface FAQService {
	FAQDto postFAQ(Long productId, FAQDto faqDto);
}
