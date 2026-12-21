package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class j4 implements s4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ m4 f30086a;

    j4(m4 m4Var) {
        this.f30086a = m4Var;
    }

    @Override // com.google.android.gms.measurement.internal.s4
    public final void a(String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            this.f30086a.a().z(new h4(this, str, "_err", bundle));
            return;
        }
        m4 m4Var = this.f30086a;
        if (m4Var.f30158l != null) {
            m4Var.f30158l.b().r().b("AppId not known when logging event", "_err");
        }
    }
}
