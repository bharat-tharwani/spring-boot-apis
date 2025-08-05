package com.example.demo;

import io.grpc.stub.StreamObserver;

public class ProductServiceImpl extends ProductServiceGrpc.ProductServiceImplBase {
    @Override
    public void getProductById(ProductProto.ProductRequest request, StreamObserver<ProductProto.ProductResponse> responseObserver) {
        ProductProto.ProductResponse response = ProductProto.ProductResponse.newBuilder()
                .setId(request.getId())
                .setName("Test Product")
                .setPrice(199.99)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}

