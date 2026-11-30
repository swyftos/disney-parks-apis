package com.google.vr.dynamite.client;

import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public interface ILoadedInstanceCreator extends IInterface {
    INativeLibraryLoader newNativeLibraryLoader(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) throws RemoteException;
}
