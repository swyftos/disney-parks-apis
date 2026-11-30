package com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
final class DiscountGroupMap extends HashMap<String, ProductInstanceList> {

    static class ProductInstanceList extends ArrayList<ProductInstance> {
        ProductInstanceList() {
        }
    }

    static Object getDeserializer() {
        return new JsonDeserializer<DiscountGroupMap>() { // from class: com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.DiscountGroupMap.1
            /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
            public DiscountGroupMap m271deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
                DiscountGroupMap discountGroupMap = new DiscountGroupMap();
                for (Map.Entry entry : jsonElement.getAsJsonObject().entrySet()) {
                    String str = (String) entry.getKey();
                    if (str != null) {
                        discountGroupMap.put(str, (ProductInstanceList) jsonDeserializationContext.deserialize((JsonElement) entry.getValue(), ProductInstanceList.class));
                    }
                }
                return discountGroupMap;
            }
        };
    }

    private DiscountGroupMap() {
    }
}
