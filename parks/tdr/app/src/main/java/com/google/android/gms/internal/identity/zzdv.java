package com.google.android.gms.internal.identity;

import android.os.RemoteException;
import com.google.android.gms.common.api.internal.C0789h;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.zzv;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class zzdv extends zzv {
    private final InterfaceC0850u f;

    zzdv(InterfaceC0850u interfaceC0850u) {
        this.f = interfaceC0850u;
    }

    @Override // com.google.android.gms.location.zzw
    public final void J2(LocationResult locationResult) throws RemoteException {
        this.f.zza().c(new C0851v(this, locationResult));
    }

    @Override // com.google.android.gms.location.zzw
    public final void L0(LocationAvailability locationAvailability) throws RemoteException {
        this.f.zza().c(new C0852w(this, locationAvailability));
    }

    final zzdv V(C0789h c0789h) {
        this.f.b(c0789h);
        return this;
    }

    @Override // com.google.android.gms.location.zzw
    public final void f() {
        this.f.zza().c(new C0853x(this));
    }

    final void r4() {
        this.f.zza().a();
    }

    final /* synthetic */ InterfaceC0850u s4() {
        return this.f;
    }
}
