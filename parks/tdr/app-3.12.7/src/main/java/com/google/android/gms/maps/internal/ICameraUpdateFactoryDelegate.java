package com.google.android.gms.maps.internal;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface ICameraUpdateFactoryDelegate extends IInterface {
    IObjectWrapper c2(LatLng latLng, float f10) throws RemoteException;

    IObjectWrapper d2(float f10, float f11) throws RemoteException;

    IObjectWrapper d3(LatLng latLng) throws RemoteException;

    IObjectWrapper w1(CameraPosition cameraPosition) throws RemoteException;
}
