package com.disney.wdpro.smed_ui.service.model;

import com.disney.wdpro.support.util.JsonUtils;
import com.google.common.collect.Maps;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.EnumMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class CustomizeText implements Serializable {
    private static final long serialVersionUID = 1;
    private EnumMap<CustomizeTextId, String> customizeText;

    public static class CustomizeTextDeserializer implements JsonDeserializer {
        @Override // com.google.gson.JsonDeserializer
        public CustomizeText deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return new CustomizeText((EnumMap) JsonUtils.populateMapFromJson(jsonElement.getAsJsonObject(), jsonDeserializationContext, new JsonUtils.KeyDeserializer<CustomizeTextId>() { // from class: com.disney.wdpro.smed_ui.service.model.CustomizeText.CustomizeTextDeserializer.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.disney.wdpro.support.util.JsonUtils.KeyDeserializer
                public CustomizeTextId deserialize(String str) {
                    for (CustomizeTextId customizeTextId : CustomizeTextId.values()) {
                        try {
                            SerializedName serializedName = (SerializedName) CustomizeTextId.class.getField(customizeTextId.toString()).getAnnotation(SerializedName.class);
                            if (serializedName != null && serializedName.value().equalsIgnoreCase(str)) {
                                return customizeTextId;
                            }
                        } catch (NoSuchFieldException unused) {
                        }
                    }
                    return null;
                }
            }, String.class, Maps.newEnumMap(CustomizeTextId.class)));
        }
    }

    public CustomizeText(EnumMap<CustomizeTextId, String> enumMap) {
        this.customizeText = enumMap;
    }

    public static CustomizeText getCustomizeText(String str, String str2) {
        EnumMap enumMapNewEnumMap = Maps.newEnumMap(CustomizeTextId.class);
        enumMapNewEnumMap.put(CustomizeTextId.TITLE, str);
        enumMapNewEnumMap.put(CustomizeTextId.DESCRIPTION, str2);
        return new CustomizeText(enumMapNewEnumMap);
    }

    public String getDescription() {
        return this.customizeText.get(CustomizeTextId.DESCRIPTION);
    }

    public String getTitle() {
        return this.customizeText.get(CustomizeTextId.TITLE);
    }
}
