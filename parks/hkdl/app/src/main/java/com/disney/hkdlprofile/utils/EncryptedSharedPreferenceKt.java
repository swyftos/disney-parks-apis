package com.disney.hkdlprofile.utils;

import android.content.Context;
import android.content.SharedPreferences;
import bp.a0;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u0002H\u0002¢\u0006\u0002\u0010\b\u001a5\u0010\t\u001a\u0004\u0018\u0001H\u0002\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00020\u000b¢\u0006\u0002\u0010\f\u001a)\u0010\r\u001a\u0004\u0018\u0001H\u0002\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u000e\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00020\u000b¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"saveEncryptedToSharedPreference", "", "T", "Landroid/content/Context;", "preferenceKey", "", "key", "model", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getDecryptedFromSharedPreference", "modelClass", "Ljava/lang/Class;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "nullSafeGsonModel", "json", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "hkdlprofile_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class EncryptedSharedPreferenceKt {
    public static final <T> T getDecryptedFromSharedPreference(Context context, String str, String str2, Class<T> cls) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "preferenceKey");
        Intrinsics.checkNotNullParameter(str2, "key");
        Intrinsics.checkNotNullParameter(cls, "modelClass");
        T t = null;
        String string = context.getSharedPreferences(str, 0).getString(str2, null);
        if (string == null) {
            return null;
        }
        String strA = a0.a(string);
        if (strA != null) {
            t = (T) nullSafeGsonModel(strA, cls);
        }
        if (t != null) {
            return t;
        }
        T t2 = (T) nullSafeGsonModel(string, cls);
        if (t2 != null) {
            saveEncryptedToSharedPreference(context, str, str2, t2);
        }
        return t2;
    }

    public static final <T> T nullSafeGsonModel(String str, Class<T> cls) {
        Intrinsics.checkNotNullParameter(str, "json");
        Intrinsics.checkNotNullParameter(cls, "modelClass");
        try {
            return (T) GsonInstrumentation.fromJson(new Gson(), str, cls);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final <T> void saveEncryptedToSharedPreference(Context context, String str, String str2, T t) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "preferenceKey");
        Intrinsics.checkNotNullParameter(str2, "key");
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
        String json = GsonInstrumentation.toJson(new Gson(), t);
        Intrinsics.checkNotNull(json);
        editorEdit.putString(str2, a0.b(json));
        editorEdit.apply();
    }
}
