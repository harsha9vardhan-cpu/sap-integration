package com.harsha.connector.sap;

import com.harsha.model.request.PurchaseOrderRequest;
import com.harsha.model.response.PurchaseOrderResponse;

public interface SAPConnector {

    PurchaseOrderResponse createPurchaseOrder(PurchaseOrderRequest request);

}