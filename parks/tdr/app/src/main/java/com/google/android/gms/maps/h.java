package com.google.android.gms.maps;

import android.graphics.Point;
import android.os.RemoteException;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.internal.IProjectionDelegate;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.gms.maps.model.r;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class h {
    private final IProjectionDelegate a;

    h(IProjectionDelegate iProjectionDelegate) {
        this.a = iProjectionDelegate;
    }

    public LatLng a(Point point) {
        C0819m.l(point);
        try {
            return this.a.T1(ObjectWrapper.r4(point));
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public r b() {
        try {
            return this.a.S0();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public Point c(LatLng latLng) {
        C0819m.l(latLng);
        try {
            return (Point) ObjectWrapper.V(this.a.H0(latLng));
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }
}
