package com.google.android.gms.maps.internal;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface IMapViewDelegate extends IInterface {
    void A1(zzas zzasVar) throws RemoteException;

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
