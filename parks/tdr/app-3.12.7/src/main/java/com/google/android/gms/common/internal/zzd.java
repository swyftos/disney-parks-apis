package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zzd extends zzac {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AbstractC2597b f26778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f26779g;

    public zzd(AbstractC2597b abstractC2597b, int i10) {
        this.f26778f = abstractC2597b;
        this.f26779g = i10;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void g1(int i10, IBinder iBinder, Bundle bundle) {
        C2608m.m(this.f26778f, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f26778f.N(i10, iBinder, bundle, this.f26779g);
        this.f26778f = null;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void k4(int i10, IBinder iBinder, X x10) {
        AbstractC2597b abstractC2597b = this.f26778f;
        C2608m.m(abstractC2597b, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        C2608m.l(x10);
        AbstractC2597b.c0(abstractC2597b, x10);
        g1(i10, iBinder, x10.f26629a);
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void m3(int i10, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }
}
