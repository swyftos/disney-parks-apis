package com.google.android.gms.internal.gtm;

import android.annotation.SuppressLint;
import com.google.android.gms.analytics.Logger;
import com.google.android.gms.common.util.VisibleForTesting;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@VisibleForTesting
@Instrumented
@Deprecated
public final class zzch {
    private static volatile Logger zzabk = new zzbr();

    @SuppressLint({"LogTagMismatch"})
    public static void zzf(String str, Object obj) {
        String string;
        zzci zzciVarZzfn = zzci.zzfn();
        if (zzciVarZzfn != null) {
            zzciVarZzfn.zze(str, obj);
        } else if (isLoggable(3)) {
            if (obj != null) {
                String strValueOf = String.valueOf(obj);
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + strValueOf.length());
                sb.append(str);
                sb.append(":");
                sb.append(strValueOf);
                string = sb.toString();
            } else {
                string = str;
            }
            LogInstrumentation.e(zzby.zzzb.get(), string);
        }
        Logger logger = zzabk;
        if (logger != null) {
            logger.error(str);
        }
    }

    @SuppressLint({"LogTagMismatch"})
    public static void zzab(String str) {
        zzci zzciVarZzfn = zzci.zzfn();
        if (zzciVarZzfn != null) {
            zzciVarZzfn.zzq(str);
        } else if (isLoggable(0)) {
            LogInstrumentation.v(zzby.zzzb.get(), str);
        }
        Logger logger = zzabk;
        if (logger != null) {
            logger.verbose(str);
        }
    }

    @SuppressLint({"LogTagMismatch"})
    public static void zzac(String str) {
        zzci zzciVarZzfn = zzci.zzfn();
        if (zzciVarZzfn != null) {
            zzciVarZzfn.zzt(str);
        } else if (isLoggable(2)) {
            LogInstrumentation.w(zzby.zzzb.get(), str);
        }
        Logger logger = zzabk;
        if (logger != null) {
            logger.warn(str);
        }
    }

    private static boolean isLoggable(int i) {
        return zzabk != null && zzabk.getLogLevel() <= i;
    }

    @VisibleForTesting
    public static void setLogger(Logger logger) {
        zzabk = logger;
    }

    @VisibleForTesting
    public static Logger getLogger() {
        return zzabk;
    }
}
