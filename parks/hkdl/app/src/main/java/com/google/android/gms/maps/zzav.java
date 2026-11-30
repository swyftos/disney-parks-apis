package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.maps.internal.IGoogleMapDelegate;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzav extends com.google.android.gms.maps.internal.zzas {
    final /* synthetic */ OnMapReadyCallback zza;

    zzav(zzaw zzawVar, OnMapReadyCallback onMapReadyCallback) {
        this.zza = onMapReadyCallback;
        Objects.requireNonNull(zzawVar);
    }

    @Override // com.google.android.gms.maps.internal.zzat
    public final void zzb(IGoogleMapDelegate iGoogleMapDelegate) throws RemoteException {
        this.zza.onMapReady(new GoogleMap(iGoogleMapDelegate));
    }
}
