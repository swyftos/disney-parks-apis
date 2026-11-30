package com.newrelic.com.google.gson;

import com.newrelic.com.google.gson.reflect.TypeToken;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public interface TypeAdapterFactory {
    <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken);
}
