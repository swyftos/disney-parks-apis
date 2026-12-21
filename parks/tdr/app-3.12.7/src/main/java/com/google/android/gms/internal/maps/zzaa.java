package com.google.android.gms.internal.maps;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface zzaa extends IInterface {
    void O() throws RemoteException;

    void R3(String str) throws RemoteException;

    void V0(float f10) throws RemoteException;

    boolean X0(zzaa zzaaVar) throws RemoteException;

    LatLng a() throws RemoteException;

    int h() throws RemoteException;

    void i2(LatLng latLng) throws RemoteException;

    String k() throws RemoteException;

    void l1(IObjectWrapper iObjectWrapper) throws RemoteException;

    String n() throws RemoteException;

    boolean p() throws RemoteException;

    void r3(String str) throws RemoteException;

    void u() throws RemoteException;
}
