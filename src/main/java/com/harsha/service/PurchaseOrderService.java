package com.harsha.service;

import com.harsha.connector.sap.SAPConnector;
import com.harsha.model.request.PurchaseOrderRequest;
import com.harsha.model.response.PurchaseOrderResponse;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PurchaseOrderService {

    @Inject
    SAPConnector sapConnector;

    public PurchaseOrderResponse createPurchaseOrder(PurchaseOrderRequest request) {

        // Business validations can be added here later

        return sapConnector.createPurchaseOrder(request);
    }

}