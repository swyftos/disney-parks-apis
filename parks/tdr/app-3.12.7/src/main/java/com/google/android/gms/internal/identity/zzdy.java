package com.google.android.gms.internal.identity;

import android.location.Location;
import com.google.android.gms.location.zzy;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class zzdy extends zzy {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC2639u f26978f;

    final /* synthetic */ InterfaceC2639u V() {
        return this.f26978f;
    }

    @Override // com.google.android.gms.location.zzz
    public final void e() {
        this.f26978f.zza().c(new C2644z(this));
    }

    @Override // com.google.android.gms.location.zzz
    public final void g0(Location location) {
        this.f26978f.zza().c(new C2643y(this, location));
    }
}
