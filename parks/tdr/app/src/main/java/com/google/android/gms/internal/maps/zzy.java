package com.google.android.gms.internal.maps;

import K4.a;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zzy extends zza implements zzaa {
    zzy(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final void O() throws RemoteException {
        V(11, S());
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final void Q3(String str) throws RemoteException {
        Parcel parcelS = S();
        parcelS.writeString(str);
        V(5, parcelS);
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final void W0(float f) throws RemoteException {
        Parcel parcelS = S();
        parcelS.writeFloat(f);
        V(27, parcelS);
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final boolean Y0(zzaa zzaaVar) throws RemoteException {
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
        int i = parcelG.readInt();
        parcelG.recycle();
        return i;
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final void h2(LatLng latLng) throws RemoteException {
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
    public final void m1(IObjectWrapper iObjectWrapper) throws RemoteException {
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
    public final void s3(String str) throws RemoteException {
        Parcel parcelS = S();
        parcelS.writeString(str);
        V(7, parcelS);
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final void u() throws RemoteException {
        V(1, S());
    }
}
