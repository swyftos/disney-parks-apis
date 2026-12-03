package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class b {
    private static ICameraUpdateFactoryDelegate a;

    public static a a(CameraPosition cameraPosition) {
        C0819m.m(cameraPosition, "cameraPosition must not be null");
        try {
            return new a(f().x1(cameraPosition));
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public static a b(LatLng latLng) {
        C0819m.m(latLng, "latLng must not be null");
        try {
            return new a(f().e3(latLng));
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public static a c(LatLng latLng, float f) {
        C0819m.m(latLng, "latLng must not be null");
        try {
            return new a(f().c2(latLng, f));
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public static a d(float f, float f2) {
        try {
            return new a(f().d2(f, f2));
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public static void e(ICameraUpdateFactoryDelegate iCameraUpdateFactoryDelegate) {
        a = (ICameraUpdateFactoryDelegate) C0819m.l(iCameraUpdateFactoryDelegate);
    }

    private static ICameraUpdateFactoryDelegate f() {
        return (ICameraUpdateFactoryDelegate) C0819m.m(a, "CameraUpdateFactory is not initialized");
    }
}
