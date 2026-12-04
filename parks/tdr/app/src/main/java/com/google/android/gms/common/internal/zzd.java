package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zzd extends zzac {
    private AbstractC0808b f;
    private final int g;

    public zzd(AbstractC0808b abstractC0808b, int i) {
        this.f = abstractC0808b;
        this.g = i;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void h1(int i, IBinder iBinder, Bundle bundle) {
        C0819m.m(this.f, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f.N(i, iBinder, bundle, this.g);
        this.f = null;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void l4(int i, IBinder iBinder, X x) {
        AbstractC0808b abstractC0808b = this.f;
        C0819m.m(abstractC0808b, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        C0819m.l(x);
        AbstractC0808b.c0(abstractC0808b, x);
        h1(i, iBinder, x.a);
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void n3(int i, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }
}
