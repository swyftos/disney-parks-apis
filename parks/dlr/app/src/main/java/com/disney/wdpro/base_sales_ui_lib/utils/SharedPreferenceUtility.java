package com.disney.wdpro.base_sales_ui_lib.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import com.google.common.base.y;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class SharedPreferenceUtility {
    private static final String DEFAULT_PREFS = "com.disney.wdpro.base_sales_ui_lib.utils.SharedPreferenceUtility";

    private SharedPreferenceUtility() {
        throw new UnsupportedOperationException("Not instantiable class.");
    }

    public static void clearAll(Context context) {
        getEditor(context).clear().commit();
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

    public static <T> T getObject(Context context, String str, String str2, Type type) {
        return (T) getObject(getSharedPreferences(context), str, str2, type);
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
        putObject(getSharedPreferences(context), str, obj, type);
    }

    public static void putString(Context context, String str, String str2) {
        getEditor(context).putString(str, str2).commit();
    }

    public static void remove(Context context, String str) {
        getEditor(context).remove(str).commit();
    }

    public static <T> T getObject(SharedPreferences sharedPreferences, String str, String str2, Type type) {
        try {
            String string = sharedPreferences.getString(str, str2);
            if (y.b(string)) {
                return null;
            }
            return (T) new ObjectInputStream(new ByteArrayInputStream(Base64.decode(string, 0))).readObject();
        } catch (IOException | ClassNotFoundException unused) {
            return null;
        }
    }

    @SuppressLint({"CommitPrefEdits"})
    public static void putObject(SharedPreferences sharedPreferences, String str, Object obj, Type type) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(obj);
            objectOutputStream.flush();
            sharedPreferences.edit().putString(str, Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0)).commit();
        } catch (IOException e) {
            throw new RuntimeException("object can not be stored", e);
        }
    }
}
