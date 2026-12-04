package com.google.android.gms.maps.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.maps.zza;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zzbz extends zza implements IUiSettingsDelegate {
    zzbz(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate");
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void F3(boolean z) throws RemoteException {
        Parcel parcelS = S();
        K4.a.c(parcelS, z);
        V(7, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void K2(boolean z) throws RemoteException {
        Parcel parcelS = S();
        K4.a.c(parcelS, z);
        V(2, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void Y3(boolean z) throws RemoteException {
        Parcel parcelS = S();
        K4.a.c(parcelS, z);
        V(4, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void n0(boolean z) throws RemoteException {
        Parcel parcelS = S();
        K4.a.c(parcelS, z);
        V(3, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void u3(boolean z) throws RemoteException {
        Parcel parcelS = S();
        K4.a.c(parcelS, z);
        V(6, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void w1(boolean z) throws RemoteException {
        Parcel parcelS = S();
        K4.a.c(parcelS, z);
        V(18, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void w3(boolean z) throws RemoteException {
        Parcel parcelS = S();
        K4.a.c(parcelS, z);
        V(5, parcelS);
    }
}
