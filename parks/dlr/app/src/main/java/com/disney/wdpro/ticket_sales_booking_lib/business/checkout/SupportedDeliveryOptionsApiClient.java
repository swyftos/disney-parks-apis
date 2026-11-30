package com.disney.wdpro.ticket_sales_booking_lib.business.checkout;

import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.DeliveryOption;
import com.google.gson.JsonParseException;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class SupportedDeliveryOptionsApiClient {
    private final y client;

    public SupportedDeliveryOptionsApiClient(y yVar) {
        this.client = yVar;
    }

    DeliveryOption fetchSupportedDeliveryOptions(String str) throws JsonParseException, IOException {
        return (DeliveryOption) this.client.c(str, DeliveryOption.class).b().m().y(DeliveryOption.getDecoder()).i().c();
    }
}
