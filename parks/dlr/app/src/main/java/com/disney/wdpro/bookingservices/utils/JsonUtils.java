package com.disney.wdpro.bookingservices.utils;

import com.google.common.base.p;
import com.google.common.base.s;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public class JsonUtils {
    private static final KeyDeserializer<String> IDENTITY_STRING_CONVERTER = new KeyDeserializer<String>() { // from class: com.disney.wdpro.bookingservices.utils.JsonUtils.1
        @Override // com.disney.wdpro.bookingservices.utils.JsonUtils.KeyDeserializer
        public String deserialize(String str) {
            return str;
        }
    };

    public interface KeyDeserializer<T> {
        T deserialize(String str);
    }

    private JsonUtils() {
        throw new UnsupportedOperationException("Not instantiable class.");
    }

    public static boolean existsAndIsAnArray(JsonObject jsonObject, String str) {
        return jsonObject.has(str) && jsonObject.get(str).isJsonArray();
    }

    public static String getLastSegment(String str) {
        try {
            String path = new URI(str).getPath();
            return path.substring(path.lastIndexOf(47) + 1);
        } catch (URISyntaxException unused) {
            return "";
        }
    }

    public static <T> p<T> getSafeOptional(p<T> pVar) {
        return pVar == null ? p.a() : pVar;
    }

    public static String getUrlFromLinks(JsonObject jsonObject, String str) {
        return jsonObject.getAsJsonObject(str).get("href").getAsString();
    }

    public static String idFromLinks(JsonObject jsonObject, String str) {
        return getLastSegment(getUrlFromLinks(jsonObject.getAsJsonObject("links"), str));
    }

    public static <V, Result extends Map<String, V>> Result populateMapFromJson(JsonObject jsonObject, JsonDeserializationContext jsonDeserializationContext, Class<V> cls, Result result) {
        return (Result) populateMapFromJson(jsonObject, jsonDeserializationContext, IDENTITY_STRING_CONVERTER, cls, result);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <K, V, Result extends Map<K, V>> Result populateMapFromJson(JsonObject jsonObject, JsonDeserializationContext jsonDeserializationContext, KeyDeserializer<K> keyDeserializer, Class<V> cls, Result result) {
        s.t(result, "outputMap == null");
        if (jsonObject != null) {
            s.t(keyDeserializer, "keyDeserializer == null");
            s.t(jsonDeserializationContext, "context == null");
            s.t(cls, "typeOfV == null");
            for (Map.Entry entry : jsonObject.entrySet()) {
                try {
                    Object objDeserialize = jsonDeserializationContext.deserialize((JsonElement) entry.getValue(), cls);
                    K kDeserialize = keyDeserializer.deserialize((String) entry.getKey());
                    if (kDeserialize != null) {
                        result.put(kDeserialize, objDeserialize);
                    }
                } catch (JsonParseException unused) {
                }
            }
        }
        return result;
    }
}
