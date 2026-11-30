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
public class ImportantInformation implements Serializable {
    private static final long serialVersionUID = 1;
    private EnumMap<ImportantInformationId, String> importantInformationMap;

    public static class ImportantInformationDeserializer implements JsonDeserializer {
        @Override // com.google.gson.JsonDeserializer
        public ImportantInformation deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return new ImportantInformation((EnumMap) JsonUtils.populateMapFromJson(jsonElement.getAsJsonObject(), jsonDeserializationContext, new JsonUtils.KeyDeserializer<ImportantInformationId>() { // from class: com.disney.wdpro.smed_ui.service.model.ImportantInformation.ImportantInformationDeserializer.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.disney.wdpro.support.util.JsonUtils.KeyDeserializer
                public ImportantInformationId deserialize(String str) {
                    for (ImportantInformationId importantInformationId : ImportantInformationId.values()) {
                        try {
                            SerializedName serializedName = (SerializedName) ImportantInformationId.class.getField(importantInformationId.toString()).getAnnotation(SerializedName.class);
                            if (serializedName != null && serializedName.value().equalsIgnoreCase(str)) {
                                return importantInformationId;
                            }
                        } catch (NoSuchFieldException unused) {
                        }
                    }
                    return null;
                }
            }, String.class, Maps.newEnumMap(ImportantInformationId.class)));
        }
    }

    public ImportantInformation(EnumMap<ImportantInformationId, String> enumMap) {
        this.importantInformationMap = enumMap;
    }

    public static ImportantInformation getImportantInformation(String str, String str2, String str3) {
        EnumMap enumMapNewEnumMap = Maps.newEnumMap(ImportantInformationId.class);
        enumMapNewEnumMap.put(ImportantInformationId.IMPORTANT_FULL_DESCRIPTION_INFORMATION, str3);
        enumMapNewEnumMap.put(ImportantInformationId.IMPORTANT_SHORT_DESCRIPTION_INFORMATION, str2);
        enumMapNewEnumMap.put(ImportantInformationId.IMPORTANT_TITLE_INFORMATION, str);
        return new ImportantInformation(enumMapNewEnumMap);
    }

    public String getBriefContent() {
        return this.importantInformationMap.get(ImportantInformationId.IMPORTANT_SHORT_DESCRIPTION_INFORMATION);
    }

    public String getFullContent() {
        return this.importantInformationMap.get(ImportantInformationId.IMPORTANT_FULL_DESCRIPTION_INFORMATION);
    }

    public EnumMap<ImportantInformationId, String> getImportantInformationMap() {
        return this.importantInformationMap;
    }

    public String getTitle() {
        return this.importantInformationMap.get(ImportantInformationId.IMPORTANT_TITLE_INFORMATION);
    }
}
