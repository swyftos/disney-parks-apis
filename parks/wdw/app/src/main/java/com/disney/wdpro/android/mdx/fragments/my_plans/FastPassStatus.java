package com.disney.wdpro.android.mdx.fragments.my_plans;

import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes33.dex */
public enum FastPassStatus {
    NONE(AnalyticsContextDataConstants.NONE_ASSET_ID),
    BOOKED("Booked"),
    REDEEMED("Redeemed");

    private final String statusName;

    public static class FastPassStatusDeserializer implements JsonDeserializer<FastPassStatus> {
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FastPassStatus deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            String asString = jsonElement.getAsString();
            FastPassStatus fastPassStatus = FastPassStatus.BOOKED;
            if (fastPassStatus.getStatusName().equalsIgnoreCase(asString)) {
                return fastPassStatus;
            }
            FastPassStatus fastPassStatus2 = FastPassStatus.REDEEMED;
            return fastPassStatus2.getStatusName().equalsIgnoreCase(asString) ? fastPassStatus2 : FastPassStatus.NONE;
        }
    }

    FastPassStatus(String str) {
        this.statusName = str;
    }

    public String getStatusName() {
        return this.statusName;
    }
}
