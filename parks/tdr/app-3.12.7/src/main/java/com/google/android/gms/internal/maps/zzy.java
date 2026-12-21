package com.google.android.gms.internal.maps;

import J4.a;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zzy extends zza implements zzaa {
    zzy(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final void O() throws RemoteException {
        V(11, S());
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final void R3(String str) throws RemoteException {
        Parcel parcelS = S();
        parcelS.writeString(str);
        V(5, parcelS);
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final void V0(float f10) throws RemoteException {
        Parcel parcelS = S();
        parcelS.writeFloat(f10);
        V(27, parcelS);
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final boolean X0(zzaa zzaaVar) throws RemoteException {
        Parcel parcelS = S();
        a.f(parcelS, zzaaVar);
        Parcel parcelG = G(16, parcelS);
        boolean zG = a.g(parcelG);
        parcelG.recycle();
        return zG;
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final LatLng a() throws RemoteException {
        Parcel parcelG = G(4, S());
        LatLng latLng = (LatLng) a.a(parcelG, LatLng.CREATOR);
        parcelG.recycle();
        return latLng;
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final int h() throws RemoteException {
        Parcel parcelG = G(17, S());
        int i10 = parcelG.readInt();
        parcelG.recycle();
        return i10;
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final void i2(LatLng latLng) throws RemoteException {
        Parcel parcelS = S();
        a.d(parcelS, latLng);
        V(3, parcelS);
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final String k() throws RemoteException {
        Parcel parcelG = G(8, S());
        String string = parcelG.readString();
        parcelG.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final void l1(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelS = S();
        a.f(parcelS, iObjectWrapper);
        V(18, parcelS);
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final String n() throws RemoteException {
        Parcel parcelG = G(6, S());
        String string = parcelG.readString();
        parcelG.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final boolean p() throws RemoteException {
        Parcel parcelG = G(13, S());
        boolean zG = a.g(parcelG);
        parcelG.recycle();
        return zG;
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final void r3(String str) throws RemoteException {
        Parcel parcelS = S();
        parcelS.writeString(str);
        V(7, parcelS);
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final void u() throws RemoteException {
        V(1, S());
    }
}
