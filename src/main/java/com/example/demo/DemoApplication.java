package com.example.demo;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args)  throws IOException, InterruptedException {
		SpringApplication.run(DemoApplication.class, args);

		// Start gRPC server manually
		Server server = ServerBuilder
				.forPort(9090)
				.addService(new ProductServiceImpl()) // Your gRPC service class
				.build();

		server.start();
		System.out.println("✅ gRPC Server started on port 9090");

		server.awaitTermination();
	}

}
