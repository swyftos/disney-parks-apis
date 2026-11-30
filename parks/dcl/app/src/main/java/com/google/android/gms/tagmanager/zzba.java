package com.google.android.gms.tagmanager;

import com.google.android.gms.common.internal.ShowFirstParty;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes5.dex */
@ShowFirstParty
@Instrumented
public final class zzba implements zzdj {
    private int zzyr = 5;

    @Override // com.google.android.gms.tagmanager.zzdj
    public final void zzav(String str) {
        if (this.zzyr <= 6) {
            LogInstrumentation.e("GoogleTagManager", str);
        }
    }

    @Override // com.google.android.gms.tagmanager.zzdj
    public final void zza(String str, Throwable th) {
        if (this.zzyr <= 6) {
            LogInstrumentation.e("GoogleTagManager", str, th);
        }
    }

    @Override // com.google.android.gms.tagmanager.zzdj
    public final void zzac(String str) {
        if (this.zzyr <= 5) {
            LogInstrumentation.w("GoogleTagManager", str);
        }
    }

    @Override // com.google.android.gms.tagmanager.zzdj
    public final void zzb(String str, Throwable th) {
        if (this.zzyr <= 5) {
            LogInstrumentation.w("GoogleTagManager", str, th);
        }
    }

    @Override // com.google.android.gms.tagmanager.zzdj
    public final void zzaw(String str) {
        if (this.zzyr <= 4) {
            LogInstrumentation.i("GoogleTagManager", str);
        }
    }

    @Override // com.google.android.gms.tagmanager.zzdj
    public final void zzax(String str) {
        if (this.zzyr <= 3) {
            LogInstrumentation.d("GoogleTagManager", str);
        }
    }

    @Override // com.google.android.gms.tagmanager.zzdj
    public final void zzab(String str) {
        if (this.zzyr <= 2) {
            LogInstrumentation.v("GoogleTagManager", str);
        }
    }

    @Override // com.google.android.gms.tagmanager.zzdj
    public final void setLogLevel(int i) {
        this.zzyr = i;
    }
}
