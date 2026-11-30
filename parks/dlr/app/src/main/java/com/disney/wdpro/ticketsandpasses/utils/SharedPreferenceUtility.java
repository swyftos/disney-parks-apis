package com.disney.wdpro.ticketsandpasses.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.common.base.y;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Instrumented
public class SharedPreferenceUtility {
    private static final String DEFAULT_PREFS = "default";

    public static boolean contains(Context context, String str) {
        return getSharedPreferences(context).contains(str);
    }

    public static boolean getBoolean(Context context, String str, boolean z) {
        return getSharedPreferences(context).getBoolean(str, z);
    }

    private static SharedPreferences.Editor getEditor(Context context) {
        return getSharedPreferences(context).edit();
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

    public static <T> T getObject(Context context, String str, String str2, Type type) {
        Gson gson = new Gson();
        String string = getSharedPreferences(context).getString(str, str2);
        if (y.b(string)) {
            return null;
        }
        return (T) GsonInstrumentation.fromJson(gson, string, type);
    }

    public static SharedPreferences getSharedPreferences(Context context) {
        return context.getSharedPreferences(DEFAULT_PREFS, 0);
    }

    public static String getString(Context context, String str, String str2) {
        return getSharedPreferences(context).getString(str, str2);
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

    public static void putObject(Context context, String str, Object obj, Type type) {
        getEditor(context).putString(str, GsonInstrumentation.toJson(new Gson(), obj, type)).commit();
    }

    public static void putString(Context context, String str, String str2) {
        getEditor(context).putString(str, str2).commit();
    }

    public static void remove(Context context, String str) {
        getEditor(context).remove(str).commit();
    }
}
