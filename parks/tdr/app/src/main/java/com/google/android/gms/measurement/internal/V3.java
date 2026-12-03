package com.google.android.gms.measurement.internal;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.F5;
import com.google.android.gms.internal.measurement.n6;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class V3 {
    final /* synthetic */ W3 a;

    V3(W3 w3) {
        this.a = w3;
    }

    final void a() {
        this.a.h();
        if (this.a.a.F().v(this.a.a.c().a())) {
            this.a.a.F().l.a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                this.a.a.b().v().a("Detected application was in foreground");
                c(this.a.a.c().a(), false);
            }
        }
    }

    final void b(long j, boolean z) {
        this.a.h();
        this.a.s();
        if (this.a.a.F().v(j)) {
            this.a.a.F().l.a(true);
            n6.b();
            if (this.a.a.z().B(null, C1366j1.B0)) {
                this.a.a.B().v();
            }
        }
        this.a.a.F().o.b(j);
        if (this.a.a.F().l.b()) {
            c(j, z);
        }
    }

    @VisibleForTesting
    final void c(long j, boolean z) {
        this.a.h();
        if (this.a.a.o()) {
            this.a.a.F().o.b(j);
            this.a.a.b().v().b("Session started, time", Long.valueOf(this.a.a.c().c()));
            long j2 = j / 1000;
            this.a.a.I().M("auto", "_sid", Long.valueOf(j2), j);
            this.a.a.F().l.a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j2);
            if (this.a.a.z().B(null, C1366j1.b0) && z) {
                bundle.putLong("_aib", 1L);
            }
            this.a.a.I().v("auto", "_s", j, bundle);
            F5.b();
            if (this.a.a.z().B(null, C1366j1.e0)) {
                String strA = this.a.a.F().t.a();
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("_ffr", strA);
                this.a.a.I().v("auto", "_ssr", j, bundle2);
            }
        }
    }
}
