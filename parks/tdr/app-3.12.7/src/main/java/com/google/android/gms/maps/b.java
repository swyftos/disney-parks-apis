package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ICameraUpdateFactoryDelegate f29356a;

    public static a a(CameraPosition cameraPosition) {
        C2608m.m(cameraPosition, "cameraPosition must not be null");
        try {
            return new a(f().w1(cameraPosition));
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public static a b(LatLng latLng) {
        C2608m.m(latLng, "latLng must not be null");
        try {
            return new a(f().d3(latLng));
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public static a c(LatLng latLng, float f10) {
        C2608m.m(latLng, "latLng must not be null");
        try {
            return new a(f().c2(latLng, f10));
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public static a d(float f10, float f11) {
        try {
            return new a(f().d2(f10, f11));
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public static void e(ICameraUpdateFactoryDelegate iCameraUpdateFactoryDelegate) {
        f29356a = (ICameraUpdateFactoryDelegate) C2608m.l(iCameraUpdateFactoryDelegate);
    }

    private static ICameraUpdateFactoryDelegate f() {
        return (ICameraUpdateFactoryDelegate) C2608m.m(f29356a, "CameraUpdateFactory is not initialized");
    }
}
