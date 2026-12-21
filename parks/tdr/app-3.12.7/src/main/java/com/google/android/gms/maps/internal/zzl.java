package com.google.android.gms.maps.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.maps.zza;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zzl extends zza implements IMapViewDelegate {
    zzl(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IMapViewDelegate");
    }

    @Override // com.google.android.gms.maps.internal.IMapViewDelegate
    public final void A1(zzas zzasVar) throws RemoteException {
        Parcel parcelS = S();
        J4.a.f(parcelS, zzasVar);
        V(9, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IMapViewDelegate
    public final void F(Bundle bundle) throws RemoteException {
        Parcel parcelS = S();
        J4.a.d(parcelS, bundle);
        V(2, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IMapViewDelegate
    public final void K() throws RemoteException {
        V(4, S());
    }

    @Override // com.google.android.gms.maps.internal.IMapViewDelegate
    public final void M(Bundle bundle) throws RemoteException {
        Parcel parcelS = S();
        J4.a.d(parcelS, bundle);
        Parcel parcelG = G(7, parcelS);
        if (parcelG.readInt() != 0) {
            bundle.readFromParcel(parcelG);
        }
        parcelG.recycle();
    }

    @Override // com.google.android.gms.maps.internal.IMapViewDelegate
    public final IObjectWrapper O1() throws RemoteException {
        Parcel parcelG = G(8, S());
        IObjectWrapper iObjectWrapperS = IObjectWrapper.Stub.S(parcelG.readStrongBinder());
        parcelG.recycle();
        return iObjectWrapperS;
    }

    @Override // com.google.android.gms.maps.internal.IMapViewDelegate
    public final void o() throws RemoteException {
        V(12, S());
    }

    @Override // com.google.android.gms.maps.internal.IMapViewDelegate
    public final void onLowMemory() throws RemoteException {
        V(6, S());
    }

    @Override // com.google.android.gms.maps.internal.IMapViewDelegate
    public final void r() throws RemoteException {
        V(5, S());
    }

    @Override // com.google.android.gms.maps.internal.IMapViewDelegate
    public final void v() throws RemoteException {
        V(3, S());
    }

    @Override // com.google.android.gms.maps.internal.IMapViewDelegate
    public final void w() throws RemoteException {
        V(13, S());
    }
}
