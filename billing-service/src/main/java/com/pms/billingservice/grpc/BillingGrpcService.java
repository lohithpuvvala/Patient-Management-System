package com.pms.billingservice.grpc;

import billing.BillingServiceGrpc.BillingServiceImplBase;
import billing.BillingResponse;
import billing.BillingRequest;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@GrpcService
public class BillingGrpcService extends BillingServiceImplBase {
    private static final Logger log = LoggerFactory.getLogger(BillingGrpcService.class);

    @Override
    public void createBillingAccount(BillingRequest billingRequest,
                                     StreamObserver<billing.BillingResponse> responseObserver) {

        log.info("createBillingAccount request received {}", billingRequest.toString());

        // Bueiness Logic is addded after this line

        // Business logic - end

        BillingResponse response = BillingResponse.newBuilder()
                .setAccountId("1234") // randomly added
                .setStatus("ACTIVE")
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
