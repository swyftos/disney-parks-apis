package com.launchdarkly.sdk.json;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Instrumented
public abstract class d {
    static final List<Class<? extends c>> a = new ArrayList();
    private static final Gson b = new GsonBuilder().serializeNulls().create();

    static <T> T a(a aVar, Type type) {
        Gson gson = b;
        return gson == null ? (T) gson.fromJson(aVar, type) : (T) GsonInstrumentation.fromJson(gson, aVar, type);
    }

    public static <T extends c> String b(T t) {
        return c(t);
    }

    static String c(Object obj) {
        Gson gson = b;
        return gson == null ? gson.toJson(obj) : GsonInstrumentation.toJson(gson, obj);
    }

    static void d(Object obj, Class<?> cls, b bVar) {
        Gson gson = b;
        if (gson == null) {
            gson.toJson(obj, cls, bVar);
        } else {
            GsonInstrumentation.toJson(gson, obj, cls, bVar);
        }
    }
}
