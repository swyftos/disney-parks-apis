package com.google.android.gms.maps;

import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzt extends com.google.android.gms.maps.internal.zzj {
    final /* synthetic */ LocationSource zza;

    zzt(GoogleMap googleMap, LocationSource locationSource) {
        this.zza = locationSource;
        Objects.requireNonNull(googleMap);
    }

    @Override // com.google.android.gms.maps.internal.ILocationSourceDelegate
    public final void activate(com.google.android.gms.maps.internal.zzaj zzajVar) {
        this.zza.activate(new zzl(this, zzajVar));
    }

    @Override // com.google.android.gms.maps.internal.ILocationSourceDelegate
    public final void deactivate() {
        this.zza.deactivate();
    }
}
