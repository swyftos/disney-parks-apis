package com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.google.common.collect.n1;
import com.google.common.collect.t2;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class ConfirmationPolicy implements Serializable {
    private static final long serialVersionUID = 1;
    private final List<String> policyContent;
    private final String policyTitle;

    public static final class Builder {
        private List<String> policyContent;
        private String policyTitle;

        public ConfirmationPolicy build() {
            return new ConfirmationPolicy(this);
        }

        public Builder withPolicyContent(List<String> list) {
            this.policyContent = list;
            return this;
        }

        public Builder withPolicyTitle(String str) {
            this.policyTitle = str;
            return this;
        }
    }

    public static class ConfirmationPolicyDeserializer implements JsonDeserializer<ConfirmationPolicy> {
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public ConfirmationPolicy m265deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            Builder builder = new Builder();
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            String asString = asJsonObject.get("name").getAsString();
            JsonArray asJsonArray = asJsonObject.get("descriptions").getAsJsonArray();
            ArrayList arrayListI = n1.i();
            for (int i = 0; i < asJsonArray.size(); i++) {
                Set<Map.Entry> setEntrySet = asJsonArray.get(i).getAsJsonObject().entrySet();
                HashSet hashSetG = t2.g();
                for (Map.Entry entry : setEntrySet) {
                    if (!hashSetG.contains(((JsonElement) entry.getValue()).getAsJsonObject().get(CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID).getAsString())) {
                        hashSetG.add(((JsonElement) entry.getValue()).getAsJsonObject().get(CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID).getAsString());
                        arrayListI.add(((JsonElement) entry.getValue()).getAsJsonObject().get("text").getAsString());
                    }
                }
            }
            return builder.withPolicyTitle(asString).withPolicyContent(arrayListI).build();
        }
    }

    public ConfirmationPolicy(Builder builder) {
        this.policyTitle = builder.policyTitle;
        this.policyContent = builder.policyContent;
    }

    public List<String> getPolicyContent() {
        return this.policyContent;
    }

    public String getPolicyTitle() {
        return this.policyTitle;
    }
}
