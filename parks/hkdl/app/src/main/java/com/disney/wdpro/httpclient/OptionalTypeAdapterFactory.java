package com.disney.wdpro.httpclient;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class OptionalTypeAdapterFactory implements TypeAdapterFactory {
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        if (com.google.common.base.m.class.isAssignableFrom(typeToken.getRawType())) {
            return new OptionalTypeAdapter(gson, typeToken);
        }
        return null;
    }
}
