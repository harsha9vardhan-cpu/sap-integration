package com.harsha.rest;

import com.harsha.model.request.PurchaseOrderRequest;
import com.harsha.model.response.PurchaseOrderResponse;
import com.harsha.service.PurchaseOrderService;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/purchase-orders")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class PurchaseOrderResource {

    @Inject
    PurchaseOrderService purchaseOrderService;

    @POST
    public PurchaseOrderResponse createPurchaseOrder(PurchaseOrderRequest request) {

        return purchaseOrderService.createPurchaseOrder(request);

    }

}