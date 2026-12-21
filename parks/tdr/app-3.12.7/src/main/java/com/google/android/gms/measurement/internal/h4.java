package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class h4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f29960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f29961b = "_err";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Bundle f29962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ j4 f29963d;

    h4(j4 j4Var, String str, String str2, Bundle bundle) {
        this.f29963d = j4Var;
        this.f29960a = str;
        this.f29962c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29963d.f30086a.k((C3212v) C2608m.l(this.f29963d.f30086a.h0().w0(this.f29960a, this.f29961b, this.f29962c, "auto", this.f29963d.f30086a.c().a(), false, true)), this.f29960a);
    }
}
