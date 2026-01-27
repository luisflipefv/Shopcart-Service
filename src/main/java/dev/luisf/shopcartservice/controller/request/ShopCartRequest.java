package dev.luisf.shopcartservice.controller.request;

import java.util.List;

public record ShopCartRequest(Long clientId, List<ProductRequest> products ) {
}
