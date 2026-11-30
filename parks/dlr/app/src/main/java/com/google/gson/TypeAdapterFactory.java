package com.google.gson;

import com.google.gson.reflect.TypeToken;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public interface TypeAdapterFactory {
    <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken);
}
