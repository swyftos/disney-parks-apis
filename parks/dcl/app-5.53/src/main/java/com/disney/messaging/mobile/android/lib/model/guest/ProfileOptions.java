package com.disney.messaging.mobile.android.lib.model.guest;

import com.braze.models.FeatureFlag;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class ProfileOptions {
    private static final Gson gson = new Gson();
    private final JsonObject json;

    public JsonObject toJson() {
        return this.json;
    }

    private ProfileOptions(JsonObject jsonObject) {
        this.json = jsonObject;
    }

    public void applyToProfile(DeliveryProfileImpl deliveryProfileImpl) {
        if (this.json.has(FeatureFlag.ENABLED)) {
            deliveryProfileImpl.setEnabled(isEnabled());
        }
        if (this.json.has("address")) {
            deliveryProfileImpl.setAddress(getAddress());
        }
        if (this.json.has("buProperties")) {
            deliveryProfileImpl.setBuProperties(getBuProperties());
        }
        if (this.json.has("tags")) {
            deliveryProfileImpl.setTags(getTags());
        }
    }

    public boolean isEnabled() {
        return this.json.get(FeatureFlag.ENABLED).getAsBoolean();
    }

    public Address getAddress() {
        Gson gson2 = gson;
        JsonElement jsonElement = this.json.get("address");
        return (Address) (gson2 == null ? gson2.fromJson(jsonElement, Address.class) : GsonInstrumentation.fromJson(gson2, jsonElement, Address.class));
    }

    public Map<String, String> getBuProperties() {
        Gson gson2 = gson;
        JsonElement jsonElement = this.json.get("buProperties");
        return (Map) (gson2 == null ? gson2.fromJson(jsonElement, Map.class) : GsonInstrumentation.fromJson(gson2, jsonElement, Map.class));
    }

    public List<String> getTags() {
        Gson gson2 = gson;
        JsonElement jsonElement = this.json.get("tags");
        return (List) (gson2 == null ? gson2.fromJson(jsonElement, List.class) : GsonInstrumentation.fromJson(gson2, jsonElement, List.class));
    }

    public static class Builder {
        JsonObject json = new JsonObject();

        public Builder address(Address address) {
            this.json.add("address", ProfileOptions.gson.toJsonTree(address));
            return this;
        }

        public ProfileOptions build() {
            return new ProfileOptions(this.json);
        }
    }
}
