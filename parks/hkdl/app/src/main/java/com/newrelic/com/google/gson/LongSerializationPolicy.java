package com.newrelic.com.google.gson;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public enum LongSerializationPolicy {
    DEFAULT { // from class: com.newrelic.com.google.gson.LongSerializationPolicy.1
        @Override // com.newrelic.com.google.gson.LongSerializationPolicy
        public JsonElement serialize(Long l) {
            return l == null ? JsonNull.INSTANCE : new JsonPrimitive(l);
        }
    },
    STRING { // from class: com.newrelic.com.google.gson.LongSerializationPolicy.2
        @Override // com.newrelic.com.google.gson.LongSerializationPolicy
        public JsonElement serialize(Long l) {
            return l == null ? JsonNull.INSTANCE : new JsonPrimitive(l.toString());
        }
    };

    public abstract JsonElement serialize(Long l);
}
