package com.disney.wdpro.httpclient;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ModelValidatorTypeAdapterFactory implements TypeAdapterFactory {
    private final x modelValidator;

    public ModelValidatorTypeAdapterFactory(x xVar) {
        com.google.common.base.s.t(xVar, "Model validator cannot be null");
        this.modelValidator = xVar;
    }

    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        final TypeAdapter delegateAdapter = gson.getDelegateAdapter(this, typeToken);
        return new TypeAdapter<T>() { // from class: com.disney.wdpro.httpclient.ModelValidatorTypeAdapterFactory.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
            public T read(JsonReader jsonReader) throws JsonParseException, IOException {
                T t = (T) delegateAdapter.read(jsonReader);
                if (t != null) {
                    ModelValidatorTypeAdapterFactory.this.modelValidator.validate(t);
                }
                return t;
            }

            public void write(JsonWriter jsonWriter, T t) throws IOException {
                delegateAdapter.write(jsonWriter, t);
            }
        };
    }
}
