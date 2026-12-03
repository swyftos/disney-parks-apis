package com.google.android.gms.maps.internal;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.GoogleMapOptions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface zzf extends IInterface {
    void H2(IObjectWrapper iObjectWrapper, int i) throws RemoteException;

    IMapViewDelegate T3(IObjectWrapper iObjectWrapper, GoogleMapOptions googleMapOptions) throws RemoteException;

    void Y2(IObjectWrapper iObjectWrapper, int i) throws RemoteException;

    int d() throws RemoteException;

    ICameraUpdateFactoryDelegate e() throws RemoteException;

    com.google.android.gms.internal.maps.zzi i() throws RemoteException;
}
