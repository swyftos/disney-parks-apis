package com.google.android.gms.maps.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.maps.zza;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.g;
import com.google.android.gms.maps.model.p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zzg extends zza implements IGoogleMapDelegate {
    zzg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IGoogleMapDelegate");
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void E0(zzi zziVar) throws RemoteException {
        Parcel parcelS = S();
        K4.a.f(parcelS, zziVar);
        V(33, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void E3(float f) throws RemoteException {
        Parcel parcelS = S();
        parcelS.writeFloat(f);
        V(92, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final boolean G2(boolean z) throws RemoteException {
        Parcel parcelS = S();
        K4.a.c(parcelS, z);
        Parcel parcelG = G(20, parcelS);
        boolean zG = K4.a.g(parcelG);
        parcelG.recycle();
        return zG;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final CameraPosition J0() throws RemoteException {
        Parcel parcelG = G(1, S());
        CameraPosition cameraPosition = (CameraPosition) K4.a.a(parcelG, CameraPosition.CREATOR);
        parcelG.recycle();
        return cameraPosition;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void S1(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelS = S();
        K4.a.f(parcelS, iObjectWrapper);
        V(5, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final IUiSettingsDelegate S3() throws RemoteException {
        IUiSettingsDelegate zzbzVar;
        Parcel parcelG = G(25, S());
        IBinder strongBinder = parcelG.readStrongBinder();
        if (strongBinder == null) {
            zzbzVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
            zzbzVar = iInterfaceQueryLocalInterface instanceof IUiSettingsDelegate ? (IUiSettingsDelegate) iInterfaceQueryLocalInterface : new zzbz(strongBinder);
        }
        parcelG.recycle();
        return zzbzVar;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void Z2(int i, int i2, int i3, int i4) throws RemoteException {
        Parcel parcelS = S();
        parcelS.writeInt(i);
        parcelS.writeInt(i2);
        parcelS.writeInt(i3);
        parcelS.writeInt(i4);
        V(39, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void b1(float f) throws RemoteException {
        Parcel parcelS = S();
        parcelS.writeFloat(f);
        V(93, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void g0(zzad zzadVar) throws RemoteException {
        Parcel parcelS = S();
        K4.a.f(parcelS, zzadVar);
        V(32, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final IProjectionDelegate getProjection() throws RemoteException {
        IProjectionDelegate zzbtVar;
        Parcel parcelG = G(26, S());
        IBinder strongBinder = parcelG.readStrongBinder();
        if (strongBinder == null) {
            zzbtVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IProjectionDelegate");
            zzbtVar = iInterfaceQueryLocalInterface instanceof IProjectionDelegate ? (IProjectionDelegate) iInterfaceQueryLocalInterface : new zzbt(strongBinder);
        }
        parcelG.recycle();
        return zzbtVar;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void h4(boolean z) throws RemoteException {
        Parcel parcelS = S();
        K4.a.c(parcelS, z);
        V(22, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void j1(int i) throws RemoteException {
        Parcel parcelS = S();
        parcelS.writeInt(i);
        V(16, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final com.google.android.gms.internal.maps.zzaa j2(g gVar) throws RemoteException {
        Parcel parcelS = S();
        K4.a.d(parcelS, gVar);
        Parcel parcelG = G(11, parcelS);
        com.google.android.gms.internal.maps.zzaa zzaaVarS = com.google.android.gms.internal.maps.zzz.S(parcelG.readStrongBinder());
        parcelG.recycle();
        return zzaaVarS;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void k3(zzp zzpVar) throws RemoteException {
        Parcel parcelS = S();
        K4.a.f(parcelS, zzpVar);
        V(99, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void l1(zzam zzamVar) throws RemoteException {
        Parcel parcelS = S();
        K4.a.f(parcelS, zzamVar);
        V(28, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void l3(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelS = S();
        K4.a.f(parcelS, iObjectWrapper);
        V(4, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final com.google.android.gms.internal.maps.zzaj n4(p pVar) throws RemoteException {
        Parcel parcelS = S();
        K4.a.d(parcelS, pVar);
        Parcel parcelG = G(13, parcelS);
        com.google.android.gms.internal.maps.zzaj zzajVarS = com.google.android.gms.internal.maps.zzai.S(parcelG.readStrongBinder());
        parcelG.recycle();
        return zzajVarS;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void q0(LatLngBounds latLngBounds) throws RemoteException {
        Parcel parcelS = S();
        K4.a.d(parcelS, latLngBounds);
        V(95, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void r2(boolean z) throws RemoteException {
        Parcel parcelS = S();
        K4.a.c(parcelS, z);
        V(41, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void t3(zzau zzauVar) throws RemoteException {
        Parcel parcelS = S();
        K4.a.f(parcelS, zzauVar);
        V(30, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void u1(zzah zzahVar) throws RemoteException {
        Parcel parcelS = S();
        K4.a.f(parcelS, zzahVar);
        V(84, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void v2(IObjectWrapper iObjectWrapper, zzd zzdVar) throws RemoteException {
        Parcel parcelS = S();
        K4.a.f(parcelS, iObjectWrapper);
        K4.a.f(parcelS, zzdVar);
        V(6, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void w2(zzaw zzawVar) throws RemoteException {
        Parcel parcelS = S();
        K4.a.f(parcelS, zzawVar);
        V(31, parcelS);
    }
}
