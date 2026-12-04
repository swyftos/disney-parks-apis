package com.google.android.gms.maps.model;

import android.graphics.Bitmap;
import android.os.RemoteException;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.internal.maps.zzi;

/* JADX INFO: renamed from: com.google.android.gms.maps.model.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1308b {
    private static zzi a;

    public static C1307a a(Bitmap bitmap) {
        C0819m.m(bitmap, "image must not be null");
        try {
            return new C1307a(d().C0(bitmap));
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public static C1307a b(int i) {
        try {
            return new C1307a(d().J1(i));
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public static void c(zzi zziVar) {
        if (a != null) {
            return;
        }
        a = (zzi) C0819m.m(zziVar, "delegate must not be null");
    }

    private static zzi d() {
        return (zzi) C0819m.m(a, "IBitmapDescriptorFactory is not initialized");
    }
}
