package dev.luisf.shopcartservice.service;

import dev.luisf.shopcartservice.client.response.PlatziProductResponse;
import dev.luisf.shopcartservice.controller.request.PaymenyRequest;
import dev.luisf.shopcartservice.controller.request.ShopCartRequest;
import dev.luisf.shopcartservice.entity.Product;
import dev.luisf.shopcartservice.entity.ShopCart;
import dev.luisf.shopcartservice.entity.Status;
import dev.luisf.shopcartservice.exceptions.BusinessException;
import dev.luisf.shopcartservice.exceptions.DataNotFoundException;
import dev.luisf.shopcartservice.repository.ShopCartRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ShopCartService {

    private final ShopCartRepository shopCartRepository;
    private final ProductService productService;

    public ShopCart getShopCartById(String id) {
        return shopCartRepository.findById(id).orElseThrow(() -> new DataNotFoundException("Carrinho de compras não encontrado"));
    }

    public ShopCart createShopCart(ShopCartRequest request){

        shopCartRepository.findByClientAndStatus(request.clientId(), Status.OPEN)
                .ifPresent(ShopCart -> {
                    throw new BusinessException("Este cliente já possui um carrinho de compras em aberto");
                });

        List<Product> products = getProducts(request);

        ShopCart cart = ShopCart.builder()
                .client(request.clientId())
                .status(Status.OPEN)
                .products(products)
                .build();
        cart.calculateTotalPrice();
        return shopCartRepository.save(cart);

    }

    public ShopCart updateShopCart(String id, ShopCartRequest request) {

        ShopCart saved = getShopCartById(id);
        List<Product> products = getProducts(request);
        saved.setProducts(products);
        saved.calculateTotalPrice();
        return shopCartRepository.save(saved);

    }

    public ShopCart payShopCart(String id, PaymenyRequest request){
        ShopCart savedShopCart = getShopCartById(id);
        savedShopCart.setPaymentMethod(request.getPaymentMethod());
        savedShopCart.setStatus(Status.SOLD);
        return shopCartRepository.save(savedShopCart);
    }

    public void delete(String id) {
        shopCartRepository.delete(getShopCartById(id));
    }

    private List<Product> getProducts(ShopCartRequest request) {
        List<Product>products = new ArrayList<>();

        request.products().forEach(productRequest -> {
            PlatziProductResponse platziProductResponse = productService.getProductById(productRequest.id());
            products.add(Product.builder()
                    .id(platziProductResponse.id())
                    .title(platziProductResponse.title())
                    .price(platziProductResponse.price())
                    .quantity(productRequest.quantity())
                    .build());
        });
        return products;
    }
}
