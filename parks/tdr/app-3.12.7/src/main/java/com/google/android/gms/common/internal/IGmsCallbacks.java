package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface IGmsCallbacks extends IInterface {
    void g1(int i10, IBinder iBinder, Bundle bundle) throws RemoteException;

    void k4(int i10, IBinder iBinder, X x10) throws RemoteException;

    void m3(int i10, Bundle bundle) throws RemoteException;
}
