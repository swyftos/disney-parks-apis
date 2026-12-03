package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class V extends L {
    public final IBinder g;
    final /* synthetic */ AbstractC0808b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(AbstractC0808b abstractC0808b, int i, IBinder iBinder, Bundle bundle) {
        super(abstractC0808b, i, bundle);
        this.h = abstractC0808b;
        this.g = iBinder;
    }

    @Override // com.google.android.gms.common.internal.L
    protected final void f(com.google.android.gms.common.b bVar) {
        if (this.h.v != null) {
            this.h.v.V(bVar);
        }
        this.h.L(bVar);
    }

    @Override // com.google.android.gms.common.internal.L
    protected final boolean g() {
        try {
            IBinder iBinder = this.g;
            C0819m.l(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            if (!this.h.E().equals(interfaceDescriptor)) {
                Log.w("GmsClient", "service descriptor mismatch: " + this.h.E() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface iInterfaceS = this.h.s(this.g);
            if (iInterfaceS == null || !(AbstractC0808b.g0(this.h, 2, 4, iInterfaceS) || AbstractC0808b.g0(this.h, 3, 4, iInterfaceS))) {
                return false;
            }
            this.h.z = null;
            AbstractC0808b abstractC0808b = this.h;
            Bundle bundleX = abstractC0808b.x();
            if (abstractC0808b.u == null) {
                return true;
            }
            this.h.u.G(bundleX);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
