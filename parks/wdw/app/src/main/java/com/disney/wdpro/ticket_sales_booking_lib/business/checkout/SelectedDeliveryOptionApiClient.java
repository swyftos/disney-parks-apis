package com.disney.wdpro.ticket_sales_booking_lib.business.checkout;

import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.DeliveryOption;
import com.google.gson.JsonParseException;
import java.io.IOException;

/* JADX INFO: loaded from: classes21.dex */
public class SelectedDeliveryOptionApiClient {
    private final x client;

    public SelectedDeliveryOptionApiClient(x xVar) {
        this.client = xVar;
    }

    DeliveryOption fetchSelectedDeliveryOption(String str) throws JsonParseException, IOException {
        return (DeliveryOption) this.client.c(str, DeliveryOption.class).b().m().y(DeliveryOption.getDecoder()).i().c();
    }
}
