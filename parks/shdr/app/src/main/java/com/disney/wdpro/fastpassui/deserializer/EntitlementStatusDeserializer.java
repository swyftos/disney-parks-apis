package com.disney.wdpro.fastpassui.deserializer;

import com.disney.wdpro.fastpassui.model.EntitlementStatus;
import com.google.common.collect.Maps;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class EntitlementStatusDeserializer implements JsonDeserializer {
    private Map<String, EntitlementStatus> entitlementStatusMap = Maps.newHashMap();

    public EntitlementStatusDeserializer() {
        for (EntitlementStatus entitlementStatus : Arrays.asList(EntitlementStatus.values())) {
            try {
                String strName = entitlementStatus.name();
                this.entitlementStatusMap.put(strName, entitlementStatus);
                SerializedName serializedName = (SerializedName) EntitlementStatus.class.getField(strName).getAnnotation(SerializedName.class);
                if (serializedName != null) {
                    this.entitlementStatusMap.put(serializedName.value(), entitlementStatus);
                }
            } catch (NoSuchFieldException unused) {
            }
        }
    }

    @Override // com.google.gson.JsonDeserializer
    public EntitlementStatus deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        EntitlementStatus entitlementStatus = this.entitlementStatusMap.get(jsonElement.getAsString());
        return entitlementStatus != null ? entitlementStatus : EntitlementStatus.NONE;
    }
}
