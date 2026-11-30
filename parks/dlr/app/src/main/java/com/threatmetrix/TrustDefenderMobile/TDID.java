package com.threatmetrix.TrustDefenderMobile;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.venuenext.vncoredata.utils.Utils;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
class TDID {
    private static final String TAG = "com.threatmetrix.TrustDefenderMobile.TDID";

    TDID() {
    }

    private static String checkLength(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() == 32) {
            return str;
        }
        if (str.length() >= 32) {
            return StringUtils.MD5(str);
        }
        return str + StringUtils.MD5(str).substring(0, 32 - str.length());
    }

    static String getAndroidID(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        if (string == null || string.equals("9774d56d682e549c") || string.length() < 15) {
            return null;
        }
        return string;
    }

    static String getCookie(String str, boolean z) {
        if (str != null && z) {
            str = StringUtils.MD5(str);
        }
        return checkLength(str);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    static String getFlashCookie$26396263(String str, String str2, String str3, boolean z) {
        StringBuilder sb;
        String strMD5;
        String str4 = Build.SERIAL;
        if (str4 == null) {
            str4 = Utils.Str.EMPTY_STRING;
        }
        if (str3 == null || str3.isEmpty() || str3.equals("000000000000000")) {
            if (str != null) {
                strMD5 = str4 + str;
            } else {
                sb = new StringBuilder();
                sb.append(str4);
                sb.append(str2);
            }
            if (z) {
                strMD5 = StringUtils.MD5(strMD5);
            }
            return checkLength(StringUtils.MD5(strMD5));
        }
        sb = new StringBuilder();
        sb.append(str4);
        sb.append(str3);
        strMD5 = sb.toString();
        if (z) {
            strMD5 = StringUtils.MD5(strMD5);
        }
        return checkLength(StringUtils.MD5(strMD5));
    }

    static String getHTML5Cookie(String str, boolean z) {
        if (z) {
            str = StringUtils.MD5(str);
        }
        return checkLength(str);
    }

    static String getIMEI(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
        } catch (SecurityException unused) {
            return Utils.Str.EMPTY_STRING;
        }
    }

    static String getPref(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("ThreatMetrixMobileSDK", 0);
        String string = sharedPreferences.getString("ThreatMetrixMobileSDK", null);
        if (string != null) {
            return string;
        }
        String lowerCase = UUID.randomUUID().toString().replace("-", Utils.Str.EMPTY_STRING).toLowerCase(Locale.US);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("ThreatMetrixMobileSDK", lowerCase);
        editorEdit.commit();
        return lowerCase;
    }

    private static String getSerial(String str, String str2, String str3) {
        String str4 = Build.SERIAL;
        if (str4 == null) {
            str4 = Utils.Str.EMPTY_STRING;
        }
        if (str3 != null && !str3.isEmpty() && !str3.equals("000000000000000")) {
            return str4 + str3;
        }
        if (str != null) {
            return str4 + str;
        }
        return str4 + str2;
    }

    static boolean isDodgySerial() {
        String str = Build.SERIAL;
        if (str != null) {
            return str.equals("unknown") || str.equals("1234567890ABCDEF");
        }
        return false;
    }
}
