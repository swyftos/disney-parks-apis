package com.disney.wdpro.commons.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.common.base.Strings;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class SharedPreferenceUtility {
    private static final String DEFAULT_PREFS = "default";

    private SharedPreferenceUtility() {
    }

    public static SharedPreferences getSharedPreferences(Context context) {
        return context.getSharedPreferences("default", 0);
    }

    private static SharedPreferences.Editor getEditor(Context context) {
        return getSharedPreferences(context).edit();
    }

    public static void putObject(Context context, String str, Object obj, Type type) {
        Gson gson = new Gson();
        getEditor(context).putString(str, !(gson instanceof Gson) ? gson.toJson(obj, type) : GsonInstrumentation.toJson(gson, obj, type)).apply();
    }

    public static <T> T getObject(Context context, String str, String str2, Type type) {
        Gson gson = new Gson();
        String string = getSharedPreferences(context).getString(str, str2);
        if (Strings.isNullOrEmpty(string)) {
            return null;
        }
        return !(gson instanceof Gson) ? (T) gson.fromJson(string, type) : (T) GsonInstrumentation.fromJson(gson, string, type);
    }

    public static void putString(Context context, String str, String str2) {
        getEditor(context).putString(str, str2).commit();
    }

    public static void putBoolean(Context context, String str, boolean z) {
        getEditor(context).putBoolean(str, z).commit();
    }

    public static void putFloat(Context context, String str, float f) {
        getEditor(context).putFloat(str, f).commit();
    }

    public static void putInt(Context context, String str, int i) {
        getEditor(context).putInt(str, i).commit();
    }

    public static void putLong(Context context, String str, long j) {
        getEditor(context).putLong(str, j).commit();
    }

    public static void remove(Context context, String str) {
        getEditor(context).remove(str).commit();
    }

    public static String getString(Context context, String str, String str2) {
        return getSharedPreferences(context).getString(str, str2);
    }

    public static boolean contains(Context context, String str) {
        return getSharedPreferences(context).contains(str);
    }

    public static boolean getBoolean(Context context, String str, boolean z) {
        return getSharedPreferences(context).getBoolean(str, z);
    }

    public static float getFloat(Context context, String str, float f) {
        return getSharedPreferences(context).getFloat(str, f);
    }

    public static int getInt(Context context, String str, int i) {
        return getSharedPreferences(context).getInt(str, i);
    }

    public static long getLong(Context context, String str, long j) {
        return getSharedPreferences(context).getLong(str, j);
    }

    public static void putObjectAsEncrypted(Context context, String str, Object obj, Type type) {
        Gson gson = new Gson();
        getEditor(context).putString(str, StringExtensionsKt.encrypt(!(gson instanceof Gson) ? gson.toJson(obj, type) : GsonInstrumentation.toJson(gson, obj, type))).apply();
    }

    public static <T> T getDecryptedObject(Context context, String str, String str2, Type type) {
        Gson gson = new Gson();
        String string = getSharedPreferences(context).getString(str, str2);
        if (string != null && !string.equals(str2)) {
            String strDecrypt = StringExtensionsKt.decrypt(string);
            if (!Strings.isNullOrEmpty(strDecrypt)) {
                try {
                    if (!(gson instanceof Gson)) {
                        return (T) gson.fromJson(strDecrypt, type);
                    }
                    return (T) GsonInstrumentation.fromJson(gson, strDecrypt, type);
                } catch (Exception unused) {
                    return null;
                }
            }
        }
        if (!Strings.isNullOrEmpty(string)) {
            try {
                if (!(gson instanceof Gson)) {
                    return (T) gson.fromJson(string, type);
                }
                return (T) GsonInstrumentation.fromJson(gson, string, type);
            } catch (JsonSyntaxException unused2) {
            }
        }
        return null;
    }

    public static void putStringAsEncrypted(Context context, String str, String str2) {
        getEditor(context).putString(str, StringExtensionsKt.encrypt(str2)).commit();
    }

    public static String getDecryptedString(Context context, String str, String str2) {
        String string = getSharedPreferences(context).getString(str, str2);
        return (string == null || string.equals(str2)) ? string : StringExtensionsKt.decrypt(string);
    }
}
