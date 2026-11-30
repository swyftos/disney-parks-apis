package com.disney.wdpro.ticket_sales_base_lib.business.checkout.models;

import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.ticket_sales_base_lib.business.Pricing;
import com.google.common.collect.q1;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SupportedDeliveryOptions implements Serializable {
    private static final long serialVersionUID = 1;
    private final Map<String, SupportedDeliveryOption> idToDeliveryOptions;

    public static class SupportedDeliveryOption implements Serializable {
        private static final long serialVersionUID = 1;
        private String deliveryItemDescription;
        private String deliveryMethodDescription;
        private String deliveryShippingDescription;
        private String id;
        private int leadTime;
        private String name;
        private String pickupArea;
        private Pricing pricing;
        private String salesType;

        public String getDeliveryItemDescription() {
            return this.deliveryItemDescription;
        }

        public String getDeliveryMethodDescription() {
            return this.deliveryMethodDescription;
        }

        public String getDeliveryShippingDescription() {
            return this.deliveryShippingDescription;
        }

        public String getId() {
            return this.id;
        }

        public int getLeadTime() {
            return this.leadTime;
        }

        public String getName() {
            return this.name;
        }

        public String getPickupArea() {
            return this.pickupArea;
        }

        public Pricing getPricing() {
            return this.pricing;
        }

        public String getSalesType() {
            return this.salesType;
        }

        public String toString() {
            return String.format("id[%s], pricing [%s], name[%s] salesType[%s] pickupArea[%s] deliveryShippingDescription[%s] deliveryMethodDescription[%s] leadTime[%s] deliveryItemDescription[%s]", this.id, this.pricing, this.name, this.salesType, this.pickupArea, this.deliveryShippingDescription, this.deliveryMethodDescription, Integer.valueOf(this.leadTime), this.deliveryItemDescription);
        }
    }

    private static class SupportedDeliveryOptionsDeserializer implements JsonDeserializer<SupportedDeliveryOptions> {
        private SupportedDeliveryOptionsDeserializer() {
        }

        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public SupportedDeliveryOptions m94deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            JsonArray asJsonArray = jsonElement.getAsJsonObject().get(APIConstants.JsonKeys.ENTRIES).getAsJsonArray();
            HashMap mapT = q1.t();
            for (int i = 0; i < asJsonArray.size(); i++) {
                SupportedDeliveryOption supportedDeliveryOption = (SupportedDeliveryOption) jsonDeserializationContext.deserialize(asJsonArray.get(i), SupportedDeliveryOption.class);
                mapT.put(supportedDeliveryOption.getId(), supportedDeliveryOption);
            }
            return new SupportedDeliveryOptions(mapT);
        }
    }

    public static h getDecoder() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(Pricing.class, new Pricing.PricingDeserializer());
        gsonBuilder.registerTypeAdapter(SupportedDeliveryOptions.class, new SupportedDeliveryOptionsDeserializer());
        return new h.a(gsonBuilder);
    }

    public SupportedDeliveryOption getSupportedDeliveryOption(String str) {
        return this.idToDeliveryOptions.get(str);
    }

    public String toString() {
        return String.format("%s", this.idToDeliveryOptions);
    }

    private SupportedDeliveryOptions(Map<String, SupportedDeliveryOption> map) {
        this.idToDeliveryOptions = map;
    }
}
