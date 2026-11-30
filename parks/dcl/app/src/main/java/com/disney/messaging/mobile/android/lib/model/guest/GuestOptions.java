package com.disney.messaging.mobile.android.lib.model.guest;

import com.disney.messaging.mobile.android.lib.model.guest.impl.GuestImpl;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class GuestOptions {
    private static final Gson gson = new Gson();
    private final JsonObject json;

    private GuestOptions(JsonObject jsonObject) {
        this.json = jsonObject;
    }

    public void applyToGuest(GuestImpl guestImpl) {
        if (this.json.has("tags")) {
            guestImpl.setTags(getTags());
        }
        if (this.json.has("languagePref")) {
            guestImpl.setLanguagePref(getLanguagePref());
        }
        if (this.json.has("buProperties")) {
            guestImpl.setBuProperties(getBuProperties());
        }
        if (this.json.has("externalId")) {
            guestImpl.setExternalId(getExternalId());
        }
        if (this.json.has("externalIdType")) {
            guestImpl.setExternalIdType(getExternalIdType());
        }
        if (this.json.has("buCreativeLabel")) {
            guestImpl.setBuCreativeLabel(getBuCreativeLabel());
        }
    }

    private List<String> getTags() {
        Gson gson2 = gson;
        JsonArray asJsonArray = this.json.get("tags").getAsJsonArray();
        return (List) (gson2 == null ? gson2.fromJson((JsonElement) asJsonArray, List.class) : GsonInstrumentation.fromJson(gson2, (JsonElement) asJsonArray, List.class));
    }

    private String getLanguagePref() {
        return this.json.get("languagePref").getAsString();
    }

    private Map<String, String> getBuProperties() {
        Gson gson2 = gson;
        JsonObject asJsonObject = this.json.get("buProperties").getAsJsonObject();
        return (Map) (gson2 == null ? gson2.fromJson((JsonElement) asJsonObject, Map.class) : GsonInstrumentation.fromJson(gson2, (JsonElement) asJsonObject, Map.class));
    }

    private String getExternalId() {
        return this.json.get("externalId").getAsString();
    }

    private ExternalIdType getExternalIdType() {
        Gson gson2 = gson;
        JsonPrimitive asJsonPrimitive = this.json.get("externalIdType").getAsJsonPrimitive();
        return (ExternalIdType) (gson2 == null ? gson2.fromJson((JsonElement) asJsonPrimitive, ExternalIdType.class) : GsonInstrumentation.fromJson(gson2, (JsonElement) asJsonPrimitive, ExternalIdType.class));
    }

    private String getBuCreativeLabel() {
        return this.json.get("buCreativeLabel").getAsString();
    }

    public static class Builder {
        JsonObject json = new JsonObject();

        public Builder externalId(String str) {
            if (str != null && !"".equals(str)) {
                this.json.addProperty("externalId", str);
            }
            return this;
        }

        public Builder externalIdType(ExternalIdType externalIdType) {
            this.json.addProperty("externalIdType", externalIdType == null ? null : externalIdType.name());
            return this;
        }

        public GuestOptions build() {
            return new GuestOptions(this.json);
        }
    }
}
