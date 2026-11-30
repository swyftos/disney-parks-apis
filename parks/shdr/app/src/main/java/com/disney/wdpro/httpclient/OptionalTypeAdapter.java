package com.disney.wdpro.httpclient;

import com.google.common.base.Optional;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
class OptionalTypeAdapter<T> extends TypeAdapter {
    private final Gson gson;
    private final Type wrappedType;

    public OptionalTypeAdapter(Gson gson, TypeToken<T> typeToken) {
        this.gson = gson;
        this.wrappedType = ((ParameterizedType) typeToken.getType()).getActualTypeArguments()[0];
    }

    @Override // com.google.gson.TypeAdapter
    public T read(JsonReader jsonReader) throws IOException {
        return (T) Optional.fromNullable(this.gson.fromJson(jsonReader, this.wrappedType));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, T t) throws IOException {
        Optional optional = (Optional) t;
        if (optional != null) {
            this.gson.toJson(optional.orNull(), this.wrappedType, jsonWriter);
            return;
        }
        boolean serializeNulls = jsonWriter.getSerializeNulls();
        jsonWriter.setSerializeNulls(false);
        jsonWriter.nullValue();
        jsonWriter.setSerializeNulls(serializeNulls);
    }
}
