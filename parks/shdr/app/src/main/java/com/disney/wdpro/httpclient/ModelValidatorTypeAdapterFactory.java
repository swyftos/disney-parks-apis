package com.disney.wdpro.httpclient;

import com.google.common.base.Preconditions;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ModelValidatorTypeAdapterFactory implements TypeAdapterFactory {
    private final ModelValidator modelValidator;

    public ModelValidatorTypeAdapterFactory(ModelValidator modelValidator) {
        Preconditions.checkNotNull(modelValidator, "Model validator cannot be null");
        this.modelValidator = modelValidator;
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter create(Gson gson, TypeToken<T> typeToken) {
        final TypeAdapter delegateAdapter = gson.getDelegateAdapter(this, typeToken);
        return new TypeAdapter() { // from class: com.disney.wdpro.httpclient.ModelValidatorTypeAdapterFactory.1
            @Override // com.google.gson.TypeAdapter
            public Object read(JsonReader jsonReader) {
                Object obj = delegateAdapter.read(jsonReader);
                if (obj != null) {
                    ModelValidatorTypeAdapterFactory.this.modelValidator.validate(obj);
                }
                return obj;
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, Object obj) {
                delegateAdapter.write(jsonWriter, obj);
            }
        };
    }
}
