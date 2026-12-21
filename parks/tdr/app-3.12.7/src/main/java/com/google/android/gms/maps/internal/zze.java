package com.google.android.gms.maps.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.maps.zza;
import com.google.android.gms.maps.GoogleMapOptions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zze extends zza implements zzf {
    zze(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.ICreator");
    }

    @Override // com.google.android.gms.maps.internal.zzf
    public final void J2(IObjectWrapper iObjectWrapper, int i10) throws RemoteException {
        Parcel parcelS = S();
        J4.a.f(parcelS, iObjectWrapper);
        parcelS.writeInt(i10);
        V(6, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.zzf
    public final IMapViewDelegate U3(IObjectWrapper iObjectWrapper, GoogleMapOptions googleMapOptions) throws RemoteException {
        IMapViewDelegate zzlVar;
        Parcel parcelS = S();
        J4.a.f(parcelS, iObjectWrapper);
        J4.a.d(parcelS, googleMapOptions);
        Parcel parcelG = G(3, parcelS);
        IBinder strongBinder = parcelG.readStrongBinder();
        if (strongBinder == null) {
            zzlVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            zzlVar = iInterfaceQueryLocalInterface instanceof IMapViewDelegate ? (IMapViewDelegate) iInterfaceQueryLocalInterface : new zzl(strongBinder);
        }
        parcelG.recycle();
        return zzlVar;
    }

    @Override // com.google.android.gms.maps.internal.zzf
    public final void Z2(IObjectWrapper iObjectWrapper, int i10) throws RemoteException {
        Parcel parcelS = S();
        J4.a.f(parcelS, iObjectWrapper);
        parcelS.writeInt(i10);
        V(10, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.zzf
    public final int d() throws RemoteException {
        Parcel parcelG = G(9, S());
        int i10 = parcelG.readInt();
        parcelG.recycle();
        return i10;
    }

    @Override // com.google.android.gms.maps.internal.zzf
    public final ICameraUpdateFactoryDelegate e() throws RemoteException {
        ICameraUpdateFactoryDelegate zzbVar;
        Parcel parcelG = G(4, S());
        IBinder strongBinder = parcelG.readStrongBinder();
        if (strongBinder == null) {
            zzbVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            zzbVar = iInterfaceQueryLocalInterface instanceof ICameraUpdateFactoryDelegate ? (ICameraUpdateFactoryDelegate) iInterfaceQueryLocalInterface : new zzb(strongBinder);
        }
        parcelG.recycle();
        return zzbVar;
    }

    @Override // com.google.android.gms.maps.internal.zzf
    public final com.google.android.gms.internal.maps.zzi i() throws RemoteException {
        Parcel parcelG = G(5, S());
        com.google.android.gms.internal.maps.zzi zziVarS = com.google.android.gms.internal.maps.zzh.S(parcelG.readStrongBinder());
        parcelG.recycle();
        return zziVarS;
    }
}
