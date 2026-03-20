package com.order.service;

import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.order.dto.OrderLineItemsDto;
import com.order.dto.OrderRequest;
import com.order.model.Order;
import com.order.model.OrderLineItem;
import com.order.repository.OrderRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {

	private final OrderRepo orderRepo;
	
	private Logger log = Logger.getLogger(OrderService.class.getName());
	

	public void placeOrder(OrderRequest orderRequest) {
		// Logic to place the order
		Order order = new Order();
		order.setOrderNumber(UUID.randomUUID().toString());
		
		if(orderRequest.getOrderNumber() == null || orderRequest.getOrderNumber().isEmpty()) {
			log.warning("Order request is empty. No order line items to process.");
			return;
		}
		List<OrderLineItem> orderLineItems = orderRequest.getOrderNumber()
				.stream()
				.map(this::mapToDto)
				.toList();
		
		order.setOrderLineItems(orderLineItems);

		orderRepo.save(order);
		log.info("Order placed successfully with order number: " + order.getOrderNumber());

	}

	public OrderLineItem mapToDto(OrderLineItemsDto orderLineItemsDto) {
		OrderLineItem orderLineItem = new OrderLineItem();
		
		orderLineItem.setPrice(orderLineItemsDto.getPrice());
		orderLineItem.setQuantity(orderLineItemsDto.getQuantity());
		orderLineItem.setSkuCode(orderLineItemsDto.getSkuCode());
		return orderLineItem;
	}

}
