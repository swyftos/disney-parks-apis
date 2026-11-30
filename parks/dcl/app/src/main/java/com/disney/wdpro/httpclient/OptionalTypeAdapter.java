package com.disney.wdpro.httpclient;

import com.google.common.base.Optional;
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

/* JADX INFO: compiled from: OptionalTypeAdapterFactory.java */
/* JADX INFO: loaded from: classes4.dex */
@Instrumented
class OptionalTypeAdapter<T> extends TypeAdapter<T> {
    private final Gson gson;
    private final Type wrappedType;

    public OptionalTypeAdapter(Gson gson, TypeToken<T> typeToken) {
        this.gson = gson;
        this.wrappedType = ((ParameterizedType) typeToken.getType()).getActualTypeArguments()[0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, T t) throws IOException {
        Optional optional = (Optional) t;
        if (optional != null) {
            Gson gson = this.gson;
            Object objOrNull = optional.orNull();
            Type type = this.wrappedType;
            if (gson == null) {
                gson.toJson(objOrNull, type, jsonWriter);
                return;
            } else {
                GsonInstrumentation.toJson(gson, objOrNull, type, jsonWriter);
                return;
            }
        }
        boolean serializeNulls = jsonWriter.getSerializeNulls();
        jsonWriter.setSerializeNulls(false);
        jsonWriter.nullValue();
        jsonWriter.setSerializeNulls(serializeNulls);
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read */
    public T read2(JsonReader jsonReader) throws IOException {
        Gson gson = this.gson;
        Type type = this.wrappedType;
        return (T) Optional.fromNullable(gson == null ? gson.fromJson(jsonReader, type) : GsonInstrumentation.fromJson(gson, jsonReader, type));
    }
}
