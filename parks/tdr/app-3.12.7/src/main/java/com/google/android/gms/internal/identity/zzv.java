package com.google.android.gms.internal.identity;

import P4.j;
import P4.m;
import android.app.PendingIntent;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface zzv extends IInterface {
    void D0(K k10, IStatusCallback iStatusCallback) throws RemoteException;

    void K1(j jVar, PendingIntent pendingIntent, IStatusCallback iStatusCallback) throws RemoteException;

    @Deprecated
    void K3(G g10) throws RemoteException;

    @Deprecated
    void V3(j jVar, PendingIntent pendingIntent, zzt zztVar) throws RemoteException;

    void Y1(C c10, IStatusCallback iStatusCallback) throws RemoteException;

    @Deprecated
    void f0(K k10, zzt zztVar) throws RemoteException;

    void f1(m mVar, zzab zzabVar, String str) throws RemoteException;

    void u1(C c10, LocationRequest locationRequest, IStatusCallback iStatusCallback) throws RemoteException;
}
