package com.google.android.gms.maps.internal;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.GoogleMapOptions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface zzf extends IInterface {
    void J2(IObjectWrapper iObjectWrapper, int i10) throws RemoteException;

    IMapViewDelegate U3(IObjectWrapper iObjectWrapper, GoogleMapOptions googleMapOptions) throws RemoteException;

    void Z2(IObjectWrapper iObjectWrapper, int i10) throws RemoteException;

    int d() throws RemoteException;

    ICameraUpdateFactoryDelegate e() throws RemoteException;

    com.google.android.gms.internal.maps.zzi i() throws RemoteException;
}
