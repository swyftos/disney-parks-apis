package com.newrelic.com.google.gson;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public interface JsonSerializationContext {
    JsonElement serialize(Object obj);

    JsonElement serialize(Object obj, Type type);
}
