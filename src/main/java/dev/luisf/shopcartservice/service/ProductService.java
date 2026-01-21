package dev.luisf.shopcartservice.service;

import dev.luisf.shopcartservice.client.PlatziStoreClient;
import dev.luisf.shopcartservice.client.response.PlatziProductResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final PlatziStoreClient platziStoreClient;

    public List<PlatziProductResponse> getAllProducts(){
        return platziStoreClient.getAllProducts();
    }

    public PlatziProductResponse getProductById(Long id){
        return platziStoreClient.getProductById(id);
    }

}
