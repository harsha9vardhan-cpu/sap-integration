package com.harsha.connector.sap;

import java.util.UUID;

import com.harsha.model.request.PurchaseOrderRequest;
import com.harsha.model.response.PurchaseOrderResponse;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DummySAPConnector implements SAPConnector {

    @Override
    public PurchaseOrderResponse createPurchaseOrder(PurchaseOrderRequest request) {

        PurchaseOrderResponse response = new PurchaseOrderResponse();

        response.setPurchaseOrderNumber(generatePurchaseOrderNumber());
        response.setStatus("SUCCESS");
        response.setMessage("Purchase Order created successfully (Dummy SAP Connector)");

        return response;
    }

    private String generatePurchaseOrderNumber() {

        return "45" + UUID.randomUUID().toString()
                .replace("-", "")
                .substring(0, 8);
    }
}