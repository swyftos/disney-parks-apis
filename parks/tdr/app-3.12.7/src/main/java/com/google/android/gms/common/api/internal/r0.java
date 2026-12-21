package com.google.android.gms.common.api.internal;

import android.app.Dialog;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class r0 extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Dialog f26530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ s0 f26531b;

    r0(s0 s0Var, Dialog dialog) {
        this.f26531b = s0Var;
        this.f26530a = dialog;
    }

    @Override // com.google.android.gms.common.api.internal.O
    public final void a() {
        this.f26531b.f26535b.o();
        if (this.f26530a.isShowing()) {
            this.f26530a.dismiss();
        }
    }
}
