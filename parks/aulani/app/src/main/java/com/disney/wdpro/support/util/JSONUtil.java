package com.disney.wdpro.support.util;

import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JSONUtil.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010\u0006\u001a\u0002H\u0007\"\b\b\u0000\u0010\u0007*\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00070\u000bH\u0007¢\u0006\u0002\u0010\fJ'\u0010\u0006\u001a\u0002H\u0007\"\b\b\u0000\u0010\u0007*\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0007¢\u0006\u0002\u0010\u000fR\u0016\u0010\u0003\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/util/JSONUtil;", "", "()V", "gsonInstance", "Lcom/google/gson/Gson;", "getGsonInstance$annotations", "deserialize", "T", "json", "", "clazz", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "typeOfT", "Ljava/lang/reflect/Type;", "(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class JSONUtil {
    public static final JSONUtil INSTANCE = new JSONUtil();
    private static final Gson gsonInstance = new Gson();

    @JvmStatic
    private static /* synthetic */ void getGsonInstance$annotations() {
    }

    private JSONUtil() {
    }

    @JvmStatic
    public static final <T> T deserialize(String json, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Gson gson = gsonInstance;
        T t = !(gson instanceof Gson) ? (T) gson.fromJson(json, clazz) : (T) GsonInstrumentation.fromJson(gson, json, clazz);
        Intrinsics.checkNotNullExpressionValue(t, "gsonInstance.fromJson(json, clazz)");
        return t;
    }

    @JvmStatic
    public static final <T> T deserialize(String json, Type typeOfT) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Gson gson = gsonInstance;
        T t = !(gson instanceof Gson) ? (T) gson.fromJson(json, typeOfT) : (T) GsonInstrumentation.fromJson(gson, json, typeOfT);
        Intrinsics.checkNotNullExpressionValue(t, "gsonInstance.fromJson(json, typeOfT)");
        return t;
    }
}
