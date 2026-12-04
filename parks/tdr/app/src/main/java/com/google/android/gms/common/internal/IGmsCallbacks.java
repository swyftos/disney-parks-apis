package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface IGmsCallbacks extends IInterface {
    void h1(int i, IBinder iBinder, Bundle bundle) throws RemoteException;

    void l4(int i, IBinder iBinder, X x) throws RemoteException;

    void n3(int i, Bundle bundle) throws RemoteException;
}
