package com.google.android.gms.internal.identity;

import android.location.Location;
import com.google.android.gms.location.zzy;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class zzdy extends zzy {
    private final InterfaceC0850u f;

    final /* synthetic */ InterfaceC0850u V() {
        return this.f;
    }

    @Override // com.google.android.gms.location.zzz
    public final void e() {
        this.f.zza().c(new C0855z(this));
    }

    @Override // com.google.android.gms.location.zzz
    public final void f0(Location location) {
        this.f.zza().c(new C0854y(this, location));
    }
}
