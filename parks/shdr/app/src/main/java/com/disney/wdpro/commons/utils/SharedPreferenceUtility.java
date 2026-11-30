package com.disney.wdpro.commons.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import com.google.common.base.Strings;
import com.google.gson.Gson;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class SharedPreferenceUtility {
    public static final String ACP_RETRIEVED_KEY = "acpRetrievedKey";
    public static final String ADOBE_TOGGLE_OFF_KEY = "adobeToggleOffKey";
    public static String AUTHORITY = null;
    private static final String DEFAULT_PREFS = "default";
    public static final String KEY_VALUES = "key_result";
    public static final String METHOD_CONTAIN_KEY = "method_contain_key";
    public static final String METHOD_EIDIT_VALUE = "method_edit";
    public static final String METHOD_QUERY_PID = "method_query_pid";
    public static final String METHOD_QUERY_VALUE = "method_query_value";
    public static final String NEW_RELIC_TOGGLE_OFF_KEY = "newRelicToggleOffKey";
    public static final String SHOW_DAILY_PARK_REMINDER_KEY = "showDailyParkReminderKey";
    public static Uri URI;

    private SharedPreferenceUtility() {
    }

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

    public static <T> T getObject(Context context, Gson gson, String str, String str2, Type type) {
        String string = getSharedPreferences(context).getString(str, str2);
        if (Strings.isNullOrEmpty(string)) {
            return null;
        }
        return (T) gson.fromJson(string, type);
    }

    public static <T> T getObject(Context context, String str, String str2, Type type) {
        return (T) getObject(context, new Gson(), str, str2, type);
    }

    public static SharedPreferences getSharedPreferences(Context context) {
        if ((AUTHORITY == null || URI == null) && context.getApplicationContext() != null) {
            AUTHORITY = context.getApplicationContext().getPackageName() + ".commons";
            URI = Uri.parse("content://" + AUTHORITY);
        }
        return context.getSharedPreferences("default", 0);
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
        getEditor(context).putString(str, new Gson().toJson(obj, type)).commit();
    }

    public static void putString(Context context, String str, String str2) {
        getEditor(context).putString(str, str2).commit();
    }

    public static void remove(Context context, String str) {
        getEditor(context).remove(str).commit();
    }
}
