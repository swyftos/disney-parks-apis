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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zzg extends zza implements IGoogleMapDelegate {
    zzg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IGoogleMapDelegate");
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void D3(float f10) throws RemoteException {
        Parcel parcelS = S();
        parcelS.writeFloat(f10);
        V(92, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void E0(zzi zziVar) throws RemoteException {
        Parcel parcelS = S();
        J4.a.f(parcelS, zziVar);
        V(33, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final CameraPosition I0() throws RemoteException {
        Parcel parcelG = G(1, S());
        CameraPosition cameraPosition = (CameraPosition) J4.a.a(parcelG, CameraPosition.CREATOR);
        parcelG.recycle();
        return cameraPosition;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final boolean I2(boolean z10) throws RemoteException {
        Parcel parcelS = S();
        J4.a.c(parcelS, z10);
        Parcel parcelG = G(20, parcelS);
        boolean zG = J4.a.g(parcelG);
        parcelG.recycle();
        return zG;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void S1(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelS = S();
        J4.a.f(parcelS, iObjectWrapper);
        V(5, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final IUiSettingsDelegate T3() throws RemoteException {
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
    public final void a1(float f10) throws RemoteException {
        Parcel parcelS = S();
        parcelS.writeFloat(f10);
        V(93, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void a3(int i10, int i11, int i12, int i13) throws RemoteException {
        Parcel parcelS = S();
        parcelS.writeInt(i10);
        parcelS.writeInt(i11);
        parcelS.writeInt(i12);
        parcelS.writeInt(i13);
        V(39, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void g4(boolean z10) throws RemoteException {
        Parcel parcelS = S();
        J4.a.c(parcelS, z10);
        V(22, parcelS);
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
    public final void h0(zzad zzadVar) throws RemoteException {
        Parcel parcelS = S();
        J4.a.f(parcelS, zzadVar);
        V(32, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void i1(int i10) throws RemoteException {
        Parcel parcelS = S();
        parcelS.writeInt(i10);
        V(16, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void j3(zzp zzpVar) throws RemoteException {
        Parcel parcelS = S();
        J4.a.f(parcelS, zzpVar);
        V(99, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void k1(zzam zzamVar) throws RemoteException {
        Parcel parcelS = S();
        J4.a.f(parcelS, zzamVar);
        V(28, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final com.google.android.gms.internal.maps.zzaa k2(g gVar) throws RemoteException {
        Parcel parcelS = S();
        J4.a.d(parcelS, gVar);
        Parcel parcelG = G(11, parcelS);
        com.google.android.gms.internal.maps.zzaa zzaaVarS = com.google.android.gms.internal.maps.zzz.S(parcelG.readStrongBinder());
        parcelG.recycle();
        return zzaaVarS;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void k3(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelS = S();
        J4.a.f(parcelS, iObjectWrapper);
        V(4, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final com.google.android.gms.internal.maps.zzaj n4(p pVar) throws RemoteException {
        Parcel parcelS = S();
        J4.a.d(parcelS, pVar);
        Parcel parcelG = G(13, parcelS);
        com.google.android.gms.internal.maps.zzaj zzajVarS = com.google.android.gms.internal.maps.zzai.S(parcelG.readStrongBinder());
        parcelG.recycle();
        return zzajVarS;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void q0(LatLngBounds latLngBounds) throws RemoteException {
        Parcel parcelS = S();
        J4.a.d(parcelS, latLngBounds);
        V(95, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void s3(zzau zzauVar) throws RemoteException {
        Parcel parcelS = S();
        J4.a.f(parcelS, zzauVar);
        V(30, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void t1(zzah zzahVar) throws RemoteException {
        Parcel parcelS = S();
        J4.a.f(parcelS, zzahVar);
        V(84, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void t2(boolean z10) throws RemoteException {
        Parcel parcelS = S();
        J4.a.c(parcelS, z10);
        V(41, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void x2(IObjectWrapper iObjectWrapper, zzd zzdVar) throws RemoteException {
        Parcel parcelS = S();
        J4.a.f(parcelS, iObjectWrapper);
        J4.a.f(parcelS, zzdVar);
        V(6, parcelS);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void y2(zzaw zzawVar) throws RemoteException {
        Parcel parcelS = S();
        J4.a.f(parcelS, zzawVar);
        V(31, parcelS);
    }
}
