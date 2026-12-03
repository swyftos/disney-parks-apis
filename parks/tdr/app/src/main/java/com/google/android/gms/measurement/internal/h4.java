package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class h4 implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ String b = "_err";
    final /* synthetic */ Bundle c;
    final /* synthetic */ j4 d;

    h4(j4 j4Var, String str, String str2, Bundle bundle) {
        this.d = j4Var;
        this.a = str;
        this.c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.a.k((C1423v) C0819m.l(this.d.a.h0().w0(this.a, this.b, this.c, "auto", this.d.a.c().a(), false, true)), this.a);
    }
}
