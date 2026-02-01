package dev.luisf.shopcartservice.exceptions;

import feign.Response;
import feign.codec.ErrorDecoder;

public class CustomErrorDecoder implements ErrorDecoder {
    @Override
    public Exception decode(String methodKey, Response response) {
        switch (response.status()){
            case 400:
                return new DataNotFoundException("Produtonão encontrado");
            default:
                return new Exception ("Erro ao buscar produto");
        }
    }
}
