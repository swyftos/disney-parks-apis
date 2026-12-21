package com.google.ar.core.dependencies;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: compiled from: IInstallService.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface h extends IInterface {
    void d(String str, List list, Bundle bundle, j jVar) throws RemoteException;

    void e(String str, Bundle bundle, j jVar) throws RemoteException;
}
