package com.newrelic.com.google.gson;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public interface JsonDeserializationContext {
    <T> T deserialize(JsonElement jsonElement, Type type) throws JsonParseException;
}
