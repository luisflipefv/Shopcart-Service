package dev.luisf.shopcartservice.service;

import dev.luisf.shopcartservice.client.response.PlatziProductResponse;
import dev.luisf.shopcartservice.controller.request.ShopCartRequest;
import dev.luisf.shopcartservice.entity.Product;
import dev.luisf.shopcartservice.entity.ShopCart;
import dev.luisf.shopcartservice.entity.Status;
import dev.luisf.shopcartservice.repository.ShopCartRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ShopCartService {

    private final ShopCartRepository shopCartRepository;
    private final ProductService productService;

    public ShopCart createShopCart(ShopCartRequest request){

        shopCartRepository.findByClientAndStatus(request.clientId(), Status.OPEN)
                .ifPresent(ShopCart -> {
                    throw new IllegalArgumentException("Este cliente já possui um carrinho de compras em aberto");
                });

        List<Product> products = new ArrayList<>();
        request.products().forEach(productRequest ->{
            PlatziProductResponse platziProductResponse = productService.getProductById(productRequest.id());

            products.add(
                    Product.builder()
                            .id(platziProductResponse.id())
                            .title(platziProductResponse.title())
                            .price(platziProductResponse.price())
                            .quantity(productRequest.quantity())
                            .build()
                    );
        } );

        ShopCart cart = ShopCart.builder()
                .client(request.clientId())
                .status(Status.OPEN)
                .products(products)
                .build();
        cart.calculateTotalPrice();
        return shopCartRepository.save(cart);

    }

}
