package com.google.android.gms.common.api.internal;

import android.app.Dialog;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class r0 extends O {
    final /* synthetic */ Dialog a;
    final /* synthetic */ s0 b;

    r0(s0 s0Var, Dialog dialog) {
        this.b = s0Var;
        this.a = dialog;
    }

    @Override // com.google.android.gms.common.api.internal.O
    public final void a() {
        this.b.b.o();
        if (this.a.isShowing()) {
            this.a.dismiss();
        }
    }
}
