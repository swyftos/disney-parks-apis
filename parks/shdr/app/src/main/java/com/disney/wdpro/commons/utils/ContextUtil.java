package com.disney.wdpro.commons.utils;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.core.os.BuildCompat;
import com.disney.wdpro.commons.push.JPushConstant;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ContextUtil {
    private ContextUtil() {
    }

    public static Context getSaveContext(Context context, String str) {
        if (!BuildCompat.isAtLeastN()) {
            return context;
        }
        Context contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
        contextCreateDeviceProtectedStorageContext.moveSharedPreferencesFrom(context, str);
        return contextCreateDeviceProtectedStorageContext;
    }

    public static void initAndroidID(Context context) {
        String string = "";
        if (TextUtils.isEmpty(SharedPreferenceUtility.getString(context, JPushConstant.DEVICE_ID, ""))) {
            try {
                string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            } catch (Exception unused) {
            }
            SharedPreferenceUtility.putString(context, JPushConstant.DEVICE_ID, string);
        }
    }
}
