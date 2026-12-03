package androidx.camera.core.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.LinkedHashSet;
import p098u.C1395p;
import p098u.O;
import p112x.InterfaceC1464z;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class CameraValidator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C1395p f7386a = new C1395p.a().b(2).a();

    public static class CameraIdListIncorrectException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7387a;

        public CameraIdListIncorrectException(String str, int i5, Throwable th) {
            super(str, th);
            this.f7387a = i5;
        }

        public int a() {
            return this.f7387a;
        }
    }

    private static class a {
        static int a(Context context) {
            return context.getDeviceId();
        }
    }

    public static void a(Context context, p112x.B b5, C1395p c1395p) throws CameraIdListIncorrectException {
        Integer numD;
        int i5 = 0;
        IllegalArgumentException illegalArgumentException = null;
        if (Build.VERSION.SDK_INT >= 34 && a.a(context) != 0) {
            LinkedHashSet<InterfaceC1464z> linkedHashSetA = b5.a();
            if (linkedHashSetA.isEmpty()) {
                throw new CameraIdListIncorrectException("No cameras available", 0, null);
            }
            O.a("CameraValidator", "Virtual device with ID: " + a.a(context) + " has " + linkedHashSetA.size() + " cameras. Skipping validation.");
            return;
        }
        if (c1395p != null) {
            try {
                numD = c1395p.d();
                if (numD == null) {
                    O.l("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e5) {
                O.d("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e5);
                return;
            }
        } else {
            numD = null;
        }
        O.a("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + numD);
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (c1395p == null || numD.intValue() == 1)) {
                C1395p.f20085d.e(b5.a());
                i5 = 1;
            }
        } catch (IllegalArgumentException e6) {
            illegalArgumentException = e6;
            O.m("CameraValidator", "Camera LENS_FACING_BACK verification failed", illegalArgumentException);
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera.front") && (c1395p == null || numD.intValue() == 0)) {
                C1395p.f20084c.e(b5.a());
                i5++;
            }
        } catch (IllegalArgumentException e7) {
            illegalArgumentException = e7;
            O.m("CameraValidator", "Camera LENS_FACING_FRONT verification failed", illegalArgumentException);
        }
        try {
            f7386a.e(b5.a());
            O.a("CameraValidator", "Found a LENS_FACING_EXTERNAL camera");
            i5++;
        } catch (IllegalArgumentException unused) {
        }
        if (illegalArgumentException == null) {
            return;
        }
        O.c("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + b5.a());
        throw new CameraIdListIncorrectException("Expected camera missing from device.", i5, illegalArgumentException);
    }
}
