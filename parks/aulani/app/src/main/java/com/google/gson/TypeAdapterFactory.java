package com.google.gson;

import com.google.gson.reflect.TypeToken;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
public interface TypeAdapterFactory {
    <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken);
}
