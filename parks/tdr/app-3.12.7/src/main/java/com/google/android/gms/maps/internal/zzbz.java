package com.google.android.gms.maps.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.maps.zza;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zzbz extends zza implements IUiSettingsDelegate {
    zzbz(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate");
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void E3(boolean z10) throws RemoteException {
        Parcel parcelS = S();
        J4.a.c(parcelS, z10);
        V(7, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void M2(boolean z10) throws RemoteException {
        Parcel parcelS = S();
        J4.a.c(parcelS, z10);
        V(2, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void Y3(boolean z10) throws RemoteException {
        Parcel parcelS = S();
        J4.a.c(parcelS, z10);
        V(4, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void n0(boolean z10) throws RemoteException {
        Parcel parcelS = S();
        J4.a.c(parcelS, z10);
        V(3, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void t3(boolean z10) throws RemoteException {
        Parcel parcelS = S();
        J4.a.c(parcelS, z10);
        V(6, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void v1(boolean z10) throws RemoteException {
        Parcel parcelS = S();
        J4.a.c(parcelS, z10);
        V(18, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void v3(boolean z10) throws RemoteException {
        Parcel parcelS = S();
        J4.a.c(parcelS, z10);
        V(5, parcelS);
    }
}
