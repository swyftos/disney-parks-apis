package com.google.android.gms.maps.internal;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface ICameraUpdateFactoryDelegate extends IInterface {
    IObjectWrapper c2(LatLng latLng, float f) throws RemoteException;

    IObjectWrapper d2(float f, float f2) throws RemoteException;

    IObjectWrapper e3(LatLng latLng) throws RemoteException;

    IObjectWrapper x1(CameraPosition cameraPosition) throws RemoteException;
}
