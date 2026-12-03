package com.google.android.gms.maps.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.maps.zza;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.r;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zzbt extends zza implements IProjectionDelegate {
    zzbt(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IProjectionDelegate");
    }

    @Override // com.google.android.gms.maps.internal.IProjectionDelegate
    public final IObjectWrapper H0(LatLng latLng) throws RemoteException {
        Parcel parcelS = S();
        K4.a.d(parcelS, latLng);
        Parcel parcelG = G(2, parcelS);
        IObjectWrapper iObjectWrapperS = IObjectWrapper.Stub.S(parcelG.readStrongBinder());
        parcelG.recycle();
        return iObjectWrapperS;
    }

    @Override // com.google.android.gms.maps.internal.IProjectionDelegate
    public final r S0() throws RemoteException {
        Parcel parcelG = G(3, S());
        r rVar = (r) K4.a.a(parcelG, r.CREATOR);
        parcelG.recycle();
        return rVar;
    }

    @Override // com.google.android.gms.maps.internal.IProjectionDelegate
    public final LatLng T1(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelS = S();
        K4.a.f(parcelS, iObjectWrapper);
        Parcel parcelG = G(1, parcelS);
        LatLng latLng = (LatLng) K4.a.a(parcelG, LatLng.CREATOR);
        parcelG.recycle();
        return latLng;
    }
}
