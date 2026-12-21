package com.google.android.gms.internal.identity;

import android.os.RemoteException;
import com.google.android.gms.common.api.internal.C2578h;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.zzv;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class zzdv extends zzv {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC2639u f26977f;

    zzdv(InterfaceC2639u interfaceC2639u) {
        this.f26977f = interfaceC2639u;
    }

    @Override // com.google.android.gms.location.zzw
    public final void K0(LocationAvailability locationAvailability) throws RemoteException {
        this.f26977f.zza().c(new C2641w(this, locationAvailability));
    }

    @Override // com.google.android.gms.location.zzw
    public final void L2(LocationResult locationResult) throws RemoteException {
        this.f26977f.zza().c(new C2640v(this, locationResult));
    }

    final zzdv V(C2578h c2578h) {
        this.f26977f.a(c2578h);
        return this;
    }

    @Override // com.google.android.gms.location.zzw
    public final void f() {
        this.f26977f.zza().c(new C2642x(this));
    }

    final void r4() {
        this.f26977f.zza().a();
    }

    final /* synthetic */ InterfaceC2639u s4() {
        return this.f26977f;
    }
}
