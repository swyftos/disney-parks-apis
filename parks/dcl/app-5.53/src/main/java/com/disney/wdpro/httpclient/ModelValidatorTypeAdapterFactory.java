package com.disney.wdpro.httpclient;

import com.google.common.base.Preconditions;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class ModelValidatorTypeAdapterFactory implements TypeAdapterFactory {
    private final ModelValidator modelValidator;

    public ModelValidatorTypeAdapterFactory(ModelValidator modelValidator) {
        Preconditions.checkNotNull(modelValidator, "Model validator cannot be null");
        this.modelValidator = modelValidator;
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
