package com.disney.wdpro.ticket_sales_base_lib.business.product;

import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DisplayNameMap implements Serializable {
    public static final String KEY_PRODUCT_ASSIGN_TICKET_AGEGROUP_LABEL = "wdproMobileAssignTicketAgeGroupLabel";
    public static final String KEY_PRODUCT_CAPTION = "wdproMobileCaption";
    public static final String KEY_PRODUCT_SUB_CAPTION = "wdproMobileSubCaption";
    public static final String KEY_PRODUCT_TICKET_BRICK_AGEGROUP_LABEL = "wdproMobileTicketBrickAgeGroupLabel";
    public static final String KEY_PRODUCT_TITLE = "wdproMobileName";
    private static final long serialVersionUID = 1;
    private final HashMap<String, DisplayName> map;

    public static class DisplayName implements Serializable {
        private static final long serialVersionUID = 1;
        private String html;
        private String text;

        public DisplayName(String str, String str2) {
            this.text = str;
            this.html = str2;
        }

        public static String getString(DisplayName displayName, Type type) {
            if (displayName != null) {
                return type == Type.HTML ? displayName.getHtmlText() : displayName.getPlainText();
            }
            return "";
        }

        public String getHtmlText() {
            return y.e(this.html).trim();
        }

        public String getPlainText() {
            return y.e(this.text).trim();
        }
    }

    public static class DisplayNameMapDeserializer implements JsonDeserializer<DisplayNameMap> {
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public DisplayNameMap m97deserialize(JsonElement jsonElement, java.lang.reflect.Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return DisplayNameMap.deserializeNames(jsonElement.getAsJsonObject(), jsonDeserializationContext);
        }
    }

    public enum Type {
        PLAIN_TEXT,
        HTML
    }

    public DisplayNameMap(HashMap<String, DisplayName> map) {
        this.map = map;
    }

    public static DisplayNameMap deserializeNames(JsonObject jsonObject, JsonDeserializationContext jsonDeserializationContext) {
        HashMap mapT = q1.t();
        for (Map.Entry entry : jsonObject.entrySet()) {
            mapT.put((String) entry.getKey(), (DisplayName) jsonDeserializationContext.deserialize((JsonElement) entry.getValue(), DisplayName.class));
        }
        return new DisplayNameMap(mapT);
    }

    public DisplayName getName(String str) {
        return this.map.get(str);
    }
}
