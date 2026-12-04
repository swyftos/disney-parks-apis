package com.google.android.gms.internal.maps;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface zzaa extends IInterface {
    void O() throws RemoteException;

    void Q3(String str) throws RemoteException;

    void W0(float f) throws RemoteException;

    boolean Y0(zzaa zzaaVar) throws RemoteException;

    LatLng a() throws RemoteException;

    int h() throws RemoteException;

    void h2(LatLng latLng) throws RemoteException;

    String k() throws RemoteException;

    void m1(IObjectWrapper iObjectWrapper) throws RemoteException;

    String n() throws RemoteException;

    boolean p() throws RemoteException;

    void s3(String str) throws RemoteException;

    void u() throws RemoteException;
}
