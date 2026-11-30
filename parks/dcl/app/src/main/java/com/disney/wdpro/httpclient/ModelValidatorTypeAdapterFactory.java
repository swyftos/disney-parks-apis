package com.disney.wdpro.httpclient;

import com.google.common.base.Preconditions;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class ModelValidatorTypeAdapterFactory implements TypeAdapterFactory {
    private final ModelValidator modelValidator;

    public ModelValidatorTypeAdapterFactory(ModelValidator modelValidator) {
        Preconditions.checkNotNull(modelValidator, "Model validator cannot be null");
        this.modelValidator = modelValidator;
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        final TypeAdapter<T> delegateAdapter = gson.getDelegateAdapter(this, typeToken);
        return new TypeAdapter<T>() { // from class: com.disney.wdpro.httpclient.ModelValidatorTypeAdapterFactory.1
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: read */
            public T read2(JsonReader jsonReader) throws IOException {
                T t = (T) delegateAdapter.read2(jsonReader);
                if (t != null) {
                    ModelValidatorTypeAdapterFactory.this.modelValidator.validate(t);
                }
                return t;
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, T t) throws IOException {
                delegateAdapter.write(jsonWriter, t);
            }
        };
    }
}
