package com.google.android.gms.maps.internal;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.g;
import com.google.android.gms.maps.model.p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface IGoogleMapDelegate extends IInterface {
    void E0(zzi zziVar) throws RemoteException;

    void E3(float f) throws RemoteException;

    boolean G2(boolean z) throws RemoteException;

    CameraPosition J0() throws RemoteException;

    void S1(IObjectWrapper iObjectWrapper) throws RemoteException;

    IUiSettingsDelegate S3() throws RemoteException;

    void Z2(int i, int i2, int i3, int i4) throws RemoteException;

    void b1(float f) throws RemoteException;

    void g0(zzad zzadVar) throws RemoteException;

    IProjectionDelegate getProjection() throws RemoteException;

    void h4(boolean z) throws RemoteException;

    void j1(int i) throws RemoteException;

    com.google.android.gms.internal.maps.zzaa j2(g gVar) throws RemoteException;

    void k3(zzp zzpVar) throws RemoteException;

    void l1(zzam zzamVar) throws RemoteException;

    void l3(IObjectWrapper iObjectWrapper) throws RemoteException;

    com.google.android.gms.internal.maps.zzaj n4(p pVar) throws RemoteException;

    void q0(LatLngBounds latLngBounds) throws RemoteException;

    void r2(boolean z) throws RemoteException;

    void t3(zzau zzauVar) throws RemoteException;

    void u1(zzah zzahVar) throws RemoteException;

    void v2(IObjectWrapper iObjectWrapper, zzd zzdVar) throws RemoteException;

    void w2(zzaw zzawVar) throws RemoteException;
}
