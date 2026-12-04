package com.google.android.gms.maps.internal;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface IMapViewDelegate extends IInterface {
    void B1(zzas zzasVar) throws RemoteException;

    void F(Bundle bundle) throws RemoteException;

    void K() throws RemoteException;

    void M(Bundle bundle) throws RemoteException;

    IObjectWrapper O1() throws RemoteException;

    void o() throws RemoteException;

    void onLowMemory() throws RemoteException;

    void r() throws RemoteException;

    void v() throws RemoteException;

    void w() throws RemoteException;
}
