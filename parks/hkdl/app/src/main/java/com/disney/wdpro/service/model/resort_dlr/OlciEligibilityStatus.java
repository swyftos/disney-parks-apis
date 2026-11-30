package com.disney.wdpro.service.model.resort_dlr;

import com.disney.wdpro.virtualqueue.service.model.Conflict;
import com.google.common.base.v;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public enum OlciEligibilityStatus {
    COMPLETED("COMPLETED"),
    NOT_APPLICABLE("NOT_APPLICABLE"),
    ACTIVE("ACTIVE"),
    UNKNOWN(Conflict.UNKNOWN_CONFLICT_TYPE);

    private String status;

    public static class OlciEligibilityStatusDeserializer implements JsonDeserializer<OlciEligibilityStatus> {
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public OlciEligibilityStatus m103deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return OlciEligibilityStatus.findStatus(jsonElement.getAsString());
        }
    }

    OlciEligibilityStatus(String str) {
        this.status = str;
    }

    public static OlciEligibilityStatus findStatus(String str) {
        try {
            return v.b(str) ? UNKNOWN : valueOf(str.replace(" ", "_").toUpperCase());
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
