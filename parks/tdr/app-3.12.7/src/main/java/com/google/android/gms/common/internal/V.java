package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class V extends L {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IBinder f26626g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ AbstractC2597b f26627h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(AbstractC2597b abstractC2597b, int i10, IBinder iBinder, Bundle bundle) {
        super(abstractC2597b, i10, bundle);
        this.f26627h = abstractC2597b;
        this.f26626g = iBinder;
    }

    @Override // com.google.android.gms.common.internal.L
    protected final void f(com.google.android.gms.common.b bVar) {
        if (this.f26627h.f26659v != null) {
            this.f26627h.f26659v.V(bVar);
        }
        this.f26627h.L(bVar);
    }

    @Override // com.google.android.gms.common.internal.L
    protected final boolean g() {
        try {
            IBinder iBinder = this.f26626g;
            C2608m.l(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            if (!this.f26627h.E().equals(interfaceDescriptor)) {
                Log.w("GmsClient", "service descriptor mismatch: " + this.f26627h.E() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface iInterfaceS = this.f26627h.s(this.f26626g);
            if (iInterfaceS == null || !(AbstractC2597b.g0(this.f26627h, 2, 4, iInterfaceS) || AbstractC2597b.g0(this.f26627h, 3, 4, iInterfaceS))) {
                return false;
            }
            this.f26627h.f26663z = null;
            AbstractC2597b abstractC2597b = this.f26627h;
            Bundle bundleX = abstractC2597b.x();
            if (abstractC2597b.f26658u == null) {
                return true;
            }
            this.f26627h.f26658u.G(bundleX);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
