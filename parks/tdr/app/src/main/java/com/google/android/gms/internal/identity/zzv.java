package com.google.android.gms.internal.identity;

import Q4.j;
import Q4.m;
import android.app.PendingIntent;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface zzv extends IInterface {
    void D0(K k, IStatusCallback iStatusCallback) throws RemoteException;

    @Deprecated
    void L3(G g) throws RemoteException;

    void U3(m mVar, zzab zzabVar, String str) throws RemoteException;

    void Y1(C c, IStatusCallback iStatusCallback) throws RemoteException;

    @Deprecated
    void b4(j jVar, PendingIntent pendingIntent, zzt zztVar) throws RemoteException;

    @Deprecated
    void e0(K k, zzt zztVar) throws RemoteException;

    void q2(j jVar, PendingIntent pendingIntent, IStatusCallback iStatusCallback) throws RemoteException;

    void v1(C c, LocationRequest locationRequest, IStatusCallback iStatusCallback) throws RemoteException;
}
