package com.google.android.gms.location;

import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface zzw extends IInterface {
    void J2(LocationResult locationResult) throws RemoteException;

    void L0(LocationAvailability locationAvailability) throws RemoteException;

    void f() throws RemoteException;
}
