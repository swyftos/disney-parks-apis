package com.disney.wdpro.service.model.resort_dlr;

import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.google.common.base.y;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public enum OlciEligibilityStatus {
    COMPLETED("COMPLETED"),
    NOT_APPLICABLE("NOT_APPLICABLE"),
    ACTIVE("ACTIVE"),
    UNKNOWN("UNKNOWN");

    private String status;

    public static class OlciEligibilityStatusDeserializer implements JsonDeserializer<OlciEligibilityStatus> {
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public OlciEligibilityStatus m77deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return OlciEligibilityStatus.findStatus(jsonElement.getAsString());
        }
    }

    OlciEligibilityStatus(String str) {
        this.status = str;
    }

    public static OlciEligibilityStatus findStatus(String str) {
        try {
            return y.b(str) ? UNKNOWN : valueOf(str.replace(SpecialEventCommerceConstants.WHITESPACE, "_").toUpperCase());
        } catch (IllegalArgumentException unused) {
            return UNKNOWN;
        }
    }

    public String getStatus() {
        return this.status;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.status;
    }
}
