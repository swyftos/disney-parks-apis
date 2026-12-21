package gherkin.deps.com.google.gson;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public enum LongSerializationPolicy {
    DEFAULT { // from class: gherkin.deps.com.google.gson.LongSerializationPolicy.1
        @Override // gherkin.deps.com.google.gson.LongSerializationPolicy
        public JsonElement serialize(Long l) {
            return new JsonPrimitive((Number) l);
        }
    },
    STRING { // from class: gherkin.deps.com.google.gson.LongSerializationPolicy.2
        @Override // gherkin.deps.com.google.gson.LongSerializationPolicy
        public JsonElement serialize(Long l) {
            return new JsonPrimitive(String.valueOf(l));
        }
    };

    public abstract JsonElement serialize(Long l);
}
