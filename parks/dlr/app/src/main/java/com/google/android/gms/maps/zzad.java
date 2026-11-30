package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.maps.internal.IGoogleMapDelegate;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
final class zzad extends com.google.android.gms.maps.internal.zzas {
    final /* synthetic */ OnMapReadyCallback zza;

    zzad(zzae zzaeVar, OnMapReadyCallback onMapReadyCallback) {
        this.zza = onMapReadyCallback;
        Objects.requireNonNull(zzaeVar);
    }

    @Override // com.google.android.gms.maps.internal.zzat
    public final void zzb(IGoogleMapDelegate iGoogleMapDelegate) throws RemoteException {
        this.zza.onMapReady(new GoogleMap(iGoogleMapDelegate));
    }
}
