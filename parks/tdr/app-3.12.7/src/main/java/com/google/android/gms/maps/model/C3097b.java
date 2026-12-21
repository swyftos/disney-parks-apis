package com.google.android.gms.maps.model;

import android.graphics.Bitmap;
import android.os.RemoteException;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.internal.maps.zzi;

/* JADX INFO: renamed from: com.google.android.gms.maps.model.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3097b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static zzi f29402a;

    public static C3096a a(Bitmap bitmap) {
        C2608m.m(bitmap, "image must not be null");
        try {
            return new C3096a(d().C0(bitmap));
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public static C3096a b(int i10) {
        try {
            return new C3096a(d().I1(i10));
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public static void c(zzi zziVar) {
        if (f29402a != null) {
            return;
        }
        f29402a = (zzi) C2608m.m(zziVar, "delegate must not be null");
    }

    private static zzi d() {
        return (zzi) C2608m.m(f29402a, "IBitmapDescriptorFactory is not initialized");
    }
}
