package com.disney.wdpro.ticket_sales_base_lib.business.checkout.models;

import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.ticket_sales_base_lib.business.Pricing;
import com.google.common.base.p;
import com.google.common.base.y;
import com.google.gson.GsonBuilder;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@SuppressFBWarnings({"NP_NULL_PARAM_DEREF_NONVIRTUAL"})
public class DeliveryOption implements Serializable {
    private static final long serialVersionUID = 1;
    private String deliveryItemDescription;
    private String deliveryMethodDescription;
    private String deliveryMethodDescriptionMobile;
    private String deliveryMethodDescriptionMobileBody;
    private String deliveryMethodDescriptionMobileHeader;
    private String deliveryShippingDescription;
    private String eTicketDescriptionMobile;
    private String id;
    private int leadTime;
    private String name;
    private String pickupArea;
    private Pricing pricing;
    private String salesType;

    public static final class DisplayDeliveryMethodDescription implements Serializable {
        private static final long serialVersionUID = 1;
        private final p<String> body;
        private final p<String> header;

        public p<String> getBody() {
            return this.body;
        }

        public p<String> getHeader() {
            return this.header;
        }

        private DisplayDeliveryMethodDescription(String str, String str2) {
            this.header = p.b(str);
            this.body = p.b(str2);
        }
    }

    public static final h getDecoder() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(Pricing.class, new Pricing.PricingDeserializer());
        return new h.a(gsonBuilder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DisplayDeliveryMethodDescription getDisplayDeliveryMethodDescriptionMobile() {
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (!y.b(this.deliveryMethodDescriptionMobileBody)) {
            return new DisplayDeliveryMethodDescription(this.deliveryMethodDescriptionMobileHeader, this.deliveryMethodDescriptionMobileBody);
        }
        return new DisplayDeliveryMethodDescription(objArr2 == true ? 1 : 0, this.deliveryMethodDescriptionMobile);
    }

    public p<String> getFinePrint() {
        return p.b(this.eTicketDescriptionMobile);
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public Pricing getPricing() {
        return this.pricing;
    }

    public String toString() {
        return String.format("id[%s], pickupArea[%s], salesType[%s], leadTime[%s], pricing[%s], deliveryMethodDescription[%s], name[%s], deliveryItemDescription[%s], deliveryShippingDescription[%s], deliveryMethodDescriptionMobile[%s], deliveryMethodDescriptionMobileHeader[%s], deliveryMethodDescriptionMobileBody[%s], eTicketDescriptionMobile[%s]", this.id, this.pickupArea, this.salesType, Integer.valueOf(this.leadTime), this.pricing, this.deliveryMethodDescription, this.name, this.deliveryItemDescription, this.deliveryShippingDescription, this.deliveryMethodDescriptionMobile, this.deliveryMethodDescriptionMobileHeader, this.deliveryMethodDescriptionMobileBody, this.eTicketDescriptionMobile);
    }
}
