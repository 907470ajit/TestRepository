package com.example.orders.service;

import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import org.springframework.stereotype.Service;

@Service
public class InvoiceUploaderService {

    private final S3Client s3Client;

    public InvoiceUploaderService(S3Client s3Client) {
        this.s3Client = s3Client;
    }

    public void uploadInvoice(String orderId, byte[] pdfBytes) {
        s3Client.putObject(PutObjectRequest.builder()
                .bucket("orders-invoices-bucket")
                .key(orderId + ".pdf")
                .build(), software.amazon.awssdk.core.sync.RequestBody.fromBytes(pdfBytes));
    }
}
