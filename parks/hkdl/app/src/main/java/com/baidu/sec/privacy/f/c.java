package com.baidu.sec.privacy.f;

import android.app.ActivityManager;
import android.content.Context;
import android.os.PowerManager;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class c {
    public static volatile boolean a = false;
    public static volatile boolean b = false;
    public static long c = 0;
    public static boolean d = false;

    public static void a(Throwable th2) {
    }

    public static boolean b(Context context) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        try {
            if (!e.a(context, new String[]{"android.permission.GET_TASKS"})) {
                return true;
            }
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager.getRunningTasks(1) == null || (runningTaskInfo = activityManager.getRunningTasks(1).get(0)) == null) {
                return false;
            }
            return context.getPackageName().equals(runningTaskInfo.topActivity.getPackageName());
        } catch (Throwable th2) {
            a(th2);
            return false;
        }
    }

    public static boolean c(Context context) {
        try {
            return ((PowerManager) context.getSystemService("power")).isScreenOn();
        } catch (Throwable th2) {
            a(th2);
            return false;
        }
    }

    public static boolean d(Context context) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - c < 1000) {
                return d;
            }
            d = c(context) && a(context);
            c = jCurrentTimeMillis;
            return d;
        } catch (Throwable th2) {
            a(th2);
        }
    }

    public static boolean a(Context context) {
        String[] strArr;
        try {
            if (a) {
                return b;
            }
            if (context == null) {
                return false;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.importanceReasonCode == 0 && (strArr = runningAppProcessInfo.pkgList) != null && strArr.length != 0 && Arrays.asList(strArr).contains(context.getPackageName())) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            a(th2);
            return false;
        }
    }

    public static void a(boolean z) {
        a = true;
        b = z;
    }
}
