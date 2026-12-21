package com.google.android.gms.common.internal;

import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@KeepForSdk
@Instrumented
public final class GmsLogger {
    private final String zza;
    private final String zzb;

    @KeepForSdk
    public GmsLogger(String str) {
        this(str, null);
    }

    private final String zza(String str) {
        String str2 = this.zzb;
        return str2 == null ? str : str2.concat(str);
    }

    private final String zzb(String str, Object... objArr) {
        String str2 = String.format(str, objArr);
        String str3 = this.zzb;
        return str3 == null ? str2 : str3.concat(str2);
    }

    @KeepForSdk
    public boolean canLog(int i) {
        return Log.isLoggable(this.zza, i);
    }

    @KeepForSdk
    public boolean canLogPii() {
        return false;
    }

    @KeepForSdk
    public void d(String str, String str2) {
        if (canLog(3)) {
            LogInstrumentation.d(str, zza(str2));
        }
    }

    @KeepForSdk
    public void e(String str, String str2) {
        if (canLog(6)) {
            LogInstrumentation.e(str, zza(str2));
        }
    }

    @KeepForSdk
    public void efmt(String str, String str2, Object... objArr) {
        if (canLog(6)) {
            LogInstrumentation.e(str, zzb(str2, objArr));
        }
    }

    @KeepForSdk
    public void i(String str, String str2) {
        if (canLog(4)) {
            LogInstrumentation.i(str, zza(str2));
        }
    }

    @KeepForSdk
    public void pii(String str, String str2) {
    }

    @KeepForSdk
    public void pii(String str, String str2, Throwable th) {
    }

    @KeepForSdk
    public void v(String str, String str2) {
        if (canLog(2)) {
            LogInstrumentation.v(str, zza(str2));
        }
    }

    @KeepForSdk
    public void w(String str, String str2) {
        if (canLog(5)) {
            LogInstrumentation.w(str, zza(str2));
        }
    }

    @KeepForSdk
    public void wfmt(String str, String str2, Object... objArr) {
        if (canLog(5)) {
            LogInstrumentation.w(this.zza, zzb(str2, objArr));
        }
    }

    @KeepForSdk
    public void wtf(String str, String str2, Throwable th) {
        if (canLog(7)) {
            LogInstrumentation.e(str, zza(str2), th);
            Log.wtf(str, zza(str2), th);
        }
    }

    @KeepForSdk
    public GmsLogger(String str, String str2) {
        Preconditions.checkNotNull(str, "log tag cannot be null");
        Preconditions.checkArgument(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.zza = str;
        if (str2 == null || str2.length() <= 0) {
            this.zzb = null;
        } else {
            this.zzb = str2;
        }
    }

    @KeepForSdk
    public void d(String str, String str2, Throwable th) {
        if (canLog(3)) {
            LogInstrumentation.d(str, zza(str2), th);
        }
    }

    @KeepForSdk
    public void e(String str, String str2, Throwable th) {
        if (canLog(6)) {
            LogInstrumentation.e(str, zza(str2), th);
        }
    }

    @KeepForSdk
    public void i(String str, String str2, Throwable th) {
        if (canLog(4)) {
            LogInstrumentation.i(str, zza(str2), th);
        }
    }

    @KeepForSdk
    public void v(String str, String str2, Throwable th) {
        if (canLog(2)) {
            LogInstrumentation.v(str, zza(str2), th);
        }
    }

    @KeepForSdk
    public void w(String str, String str2, Throwable th) {
        if (canLog(5)) {
            LogInstrumentation.w(str, zza(str2), th);
        }
    }
}
