package com.google.android.gms.vision;

import android.annotation.SuppressLint;
import android.util.Log;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@KeepForSdk
@Instrumented
public class L {

    @RecentlyNonNull
    @KeepForSdk
    public static final String TAG = "Vision";

    @KeepForSdk
    public static int d(@RecentlyNonNull String str, @RecentlyNonNull Object... objArr) {
        if (Log.isLoggable(TAG, 3)) {
            return LogInstrumentation.d(TAG, String.format(str, objArr));
        }
        return 0;
    }

    @KeepForSdk
    public static int e(@RecentlyNonNull String str, @RecentlyNonNull Object... objArr) {
        if (Log.isLoggable(TAG, 6)) {
            return LogInstrumentation.e(TAG, String.format(str, objArr));
        }
        return 0;
    }

    @KeepForSdk
    public static int i(@RecentlyNonNull String str, @RecentlyNonNull Object... objArr) {
        if (Log.isLoggable(TAG, 4)) {
            return LogInstrumentation.i(TAG, String.format(str, objArr));
        }
        return 0;
    }

    @KeepForSdk
    public static int v(@RecentlyNonNull String str, @RecentlyNonNull Object... objArr) {
        if (Log.isLoggable(TAG, 2)) {
            return LogInstrumentation.v(TAG, String.format(str, objArr));
        }
        return 0;
    }

    @KeepForSdk
    public static int w(@RecentlyNonNull String str, @RecentlyNonNull Object... objArr) {
        if (Log.isLoggable(TAG, 5)) {
            return LogInstrumentation.w(TAG, String.format(str, objArr));
        }
        return 0;
    }

    @KeepForSdk
    public static int d(@RecentlyNonNull Throwable th, @RecentlyNonNull String str, @RecentlyNonNull Object... objArr) {
        if (Log.isLoggable(TAG, 3)) {
            return LogInstrumentation.d(TAG, String.format(str, objArr), th);
        }
        return 0;
    }

    @KeepForSdk
    @SuppressLint({"LogTagMismatch"})
    public static int e(@RecentlyNonNull Throwable th, @RecentlyNonNull String str, @RecentlyNonNull Object... objArr) {
        if (!Log.isLoggable(TAG, 6)) {
            return 0;
        }
        if (Log.isLoggable(TAG, 3)) {
            return LogInstrumentation.e(TAG, String.format(str, objArr), th);
        }
        String str2 = String.format(str, objArr);
        String strValueOf = String.valueOf(th);
        StringBuilder sb = new StringBuilder(str2.length() + 2 + strValueOf.length());
        sb.append(str2);
        sb.append(": ");
        sb.append(strValueOf);
        return LogInstrumentation.e(TAG, sb.toString());
    }

    @KeepForSdk
    @SuppressLint({"LogTagMismatch"})
    public static int w(@RecentlyNonNull Throwable th, @RecentlyNonNull String str, @RecentlyNonNull Object... objArr) {
        if (!Log.isLoggable(TAG, 5)) {
            return 0;
        }
        if (Log.isLoggable(TAG, 3)) {
            return LogInstrumentation.w(TAG, String.format(str, objArr), th);
        }
        String str2 = String.format(str, objArr);
        String strValueOf = String.valueOf(th);
        StringBuilder sb = new StringBuilder(str2.length() + 2 + strValueOf.length());
        sb.append(str2);
        sb.append(": ");
        sb.append(strValueOf);
        return LogInstrumentation.w(TAG, sb.toString());
    }
}
