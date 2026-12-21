package androidx.camera.core.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.LinkedHashSet;
import p261u.C5144p;
import p261u.O;
import p300x.InterfaceC5677z;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class CameraValidator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C5144p f16738a = new C5144p.a().b(2).a();

    public static class CameraIdListIncorrectException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f16739a;

        public CameraIdListIncorrectException(String str, int i10, Throwable th) {
            super(str, th);
            this.f16739a = i10;
        }

        public int a() {
            return this.f16739a;
        }
    }

    private static class a {
        static int a(Context context) {
            return context.getDeviceId();
        }
    }

    public static void a(Context context, p300x.B b10, C5144p c5144p) throws CameraIdListIncorrectException {
        Integer numD;
        int i10 = 0;
        IllegalArgumentException illegalArgumentException = null;
        if (Build.VERSION.SDK_INT >= 34 && a.a(context) != 0) {
            LinkedHashSet<InterfaceC5677z> linkedHashSetA = b10.a();
            if (linkedHashSetA.isEmpty()) {
                throw new CameraIdListIncorrectException("No cameras available", 0, null);
            }
            O.a("CameraValidator", "Virtual device with ID: " + a.a(context) + " has " + linkedHashSetA.size() + " cameras. Skipping validation.");
            return;
        }
        if (c5144p != null) {
            try {
                numD = c5144p.d();
                if (numD == null) {
                    O.l("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e10) {
                O.d("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e10);
                return;
            }
        } else {
            numD = null;
        }
        O.a("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + numD);
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (c5144p == null || numD.intValue() == 1)) {
                C5144p.f54766d.e(b10.a());
                i10 = 1;
            }
        } catch (IllegalArgumentException e11) {
            illegalArgumentException = e11;
            O.m("CameraValidator", "Camera LENS_FACING_BACK verification failed", illegalArgumentException);
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera.front") && (c5144p == null || numD.intValue() == 0)) {
                C5144p.f54765c.e(b10.a());
                i10++;
            }
        } catch (IllegalArgumentException e12) {
            illegalArgumentException = e12;
            O.m("CameraValidator", "Camera LENS_FACING_FRONT verification failed", illegalArgumentException);
        }
        try {
            f16738a.e(b10.a());
            O.a("CameraValidator", "Found a LENS_FACING_EXTERNAL camera");
            i10++;
        } catch (IllegalArgumentException unused) {
        }
        if (illegalArgumentException == null) {
            return;
        }
        O.c("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + b10.a());
        throw new CameraIdListIncorrectException("Expected camera missing from device.", i10, illegalArgumentException);
    }
}
