package com.google.android.gms.maps.internal;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.g;
import com.google.android.gms.maps.model.p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface IGoogleMapDelegate extends IInterface {
    void D3(float f10) throws RemoteException;

    void E0(zzi zziVar) throws RemoteException;

    CameraPosition I0() throws RemoteException;

    boolean I2(boolean z10) throws RemoteException;

    void S1(IObjectWrapper iObjectWrapper) throws RemoteException;

    IUiSettingsDelegate T3() throws RemoteException;

    void a1(float f10) throws RemoteException;

    void a3(int i10, int i11, int i12, int i13) throws RemoteException;

    void g4(boolean z10) throws RemoteException;

    IProjectionDelegate getProjection() throws RemoteException;

    void h0(zzad zzadVar) throws RemoteException;

    void i1(int i10) throws RemoteException;

    void j3(zzp zzpVar) throws RemoteException;

    void k1(zzam zzamVar) throws RemoteException;

    com.google.android.gms.internal.maps.zzaa k2(g gVar) throws RemoteException;

    void k3(IObjectWrapper iObjectWrapper) throws RemoteException;

    com.google.android.gms.internal.maps.zzaj n4(p pVar) throws RemoteException;

    void q0(LatLngBounds latLngBounds) throws RemoteException;

    void s3(zzau zzauVar) throws RemoteException;

    void t1(zzah zzahVar) throws RemoteException;

    void t2(boolean z10) throws RemoteException;

    void x2(IObjectWrapper iObjectWrapper, zzd zzdVar) throws RemoteException;

    void y2(zzaw zzawVar) throws RemoteException;
}
