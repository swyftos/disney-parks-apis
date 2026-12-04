package Sb;

import S.k;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.core.content.d;

/* JADX INFO: compiled from: PermissionUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class b {
    private static final k<String, Integer> a;

    static {
        k<String, Integer> kVar = new k<>(13);
        a = kVar;
        kVar.put("com.android.voicemail.permission.ADD_VOICEMAIL", 14);
        kVar.put("android.permission.READ_CALL_LOG", 16);
        kVar.put("android.permission.READ_EXTERNAL_STORAGE", 16);
        kVar.put("android.permission.WRITE_CALL_LOG", 16);
        kVar.put("android.permission.BODY_SENSORS", 20);
        kVar.put("android.permission.SYSTEM_ALERT_WINDOW", 23);
        kVar.put("android.permission.WRITE_SETTINGS", 23);
        kVar.put("android.permission.READ_PHONE_NUMBERS", 26);
        kVar.put("android.permission.ANSWER_PHONE_CALLS", 26);
        kVar.put("android.permission.ACCEPT_HANDOVER", 28);
        kVar.put("android.permission.ACTIVITY_RECOGNITION", 29);
        kVar.put("android.permission.ACCESS_MEDIA_LOCATION", 29);
        kVar.put("android.permission.ACCESS_BACKGROUND_LOCATION", 29);
    }

    private static boolean a(Context context, String str) {
        try {
            return d.b(context, str) == 0;
        } catch (RuntimeException unused) {
        }
    }

    public static boolean b(Context context, String... strArr) {
        for (String str : strArr) {
            if (c(str) && !a(context, str)) {
                return false;
            }
        }
        return true;
    }

    private static boolean c(String str) {
        Integer num = (Integer) a.get(str);
        return num == null || Build.VERSION.SDK_INT >= num.intValue();
    }

    public static boolean d(Activity activity, String... strArr) {
        for (String str : strArr) {
            if (androidx.core.app.a.q(activity, str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean e(int... iArr) {
        if (iArr.length == 0) {
            return false;
        }
        for (int i : iArr) {
            if (i != 0) {
                return false;
            }
        }
        return true;
    }
}
