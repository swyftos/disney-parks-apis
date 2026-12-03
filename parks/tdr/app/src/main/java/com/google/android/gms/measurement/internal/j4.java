package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class j4 implements s4 {
    final /* synthetic */ m4 a;

    j4(m4 m4Var) {
        this.a = m4Var;
    }

    @Override // com.google.android.gms.measurement.internal.s4
    public final void a(String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            this.a.a().z(new h4(this, str, "_err", bundle));
            return;
        }
        m4 m4Var = this.a;
        if (m4Var.l != null) {
            m4Var.l.b().r().b("AppId not known when logging event", "_err");
        }
    }
}
