package com.google.android.gms.maps.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.maps.zza;
import com.google.android.gms.maps.GoogleMapOptions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zze extends zza implements zzf {
    zze(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.ICreator");
    }

    @Override // com.google.android.gms.maps.internal.zzf
    public final void H2(IObjectWrapper iObjectWrapper, int i) throws RemoteException {
        Parcel parcelS = S();
        K4.a.f(parcelS, iObjectWrapper);
        parcelS.writeInt(i);
        V(6, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.zzf
    public final IMapViewDelegate T3(IObjectWrapper iObjectWrapper, GoogleMapOptions googleMapOptions) throws RemoteException {
        IMapViewDelegate zzlVar;
        Parcel parcelS = S();
        K4.a.f(parcelS, iObjectWrapper);
        K4.a.d(parcelS, googleMapOptions);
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
    public final void Y2(IObjectWrapper iObjectWrapper, int i) throws RemoteException {
        Parcel parcelS = S();
        K4.a.f(parcelS, iObjectWrapper);
        parcelS.writeInt(i);
        V(10, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.zzf
    public final int d() throws RemoteException {
        Parcel parcelG = G(9, S());
        int i = parcelG.readInt();
        parcelG.recycle();
        return i;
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
