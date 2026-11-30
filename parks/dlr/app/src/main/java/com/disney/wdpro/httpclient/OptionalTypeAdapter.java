package com.disney.wdpro.httpclient;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Instrumented
class OptionalTypeAdapter<T> extends TypeAdapter<T> {
    private final Gson gson;
    private final Type wrappedType;

    public OptionalTypeAdapter(Gson gson, TypeToken<T> typeToken) {
        this.gson = gson;
        this.wrappedType = ((ParameterizedType) typeToken.getType()).getActualTypeArguments()[0];
    }

    public T read(JsonReader jsonReader) throws IOException {
        Gson gson = this.gson;
        Type type = this.wrappedType;
        return (T) com.google.common.base.p.b(gson == null ? gson.fromJson(jsonReader, type) : GsonInstrumentation.fromJson(gson, jsonReader, type));
    }

    public void write(JsonWriter jsonWriter, T t) throws IOException {
        com.google.common.base.p pVar = (com.google.common.base.p) t;
        if (pVar == null) {
            boolean serializeNulls = jsonWriter.getSerializeNulls();
            jsonWriter.setSerializeNulls(false);
            jsonWriter.nullValue();
            jsonWriter.setSerializeNulls(serializeNulls);
            return;
        }
        Gson gson = this.gson;
        Object objH = pVar.h();
        Type type = this.wrappedType;
        if (gson == null) {
            gson.toJson(objH, type, jsonWriter);
        } else {
            GsonInstrumentation.toJson(gson, objH, type, jsonWriter);
        }
    }
}
