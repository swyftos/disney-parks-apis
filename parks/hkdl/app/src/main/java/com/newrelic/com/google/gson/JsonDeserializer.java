package com.newrelic.com.google.gson;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public interface JsonDeserializer<T> {
    T deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException;
}
