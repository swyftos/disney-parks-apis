package com.google.android.gms.maps.internal;

import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes3.dex */
public interface ILocationSourceDelegate extends IInterface {
    void activate(zzaj zzajVar) throws RemoteException;

    void deactivate() throws RemoteException;
}
