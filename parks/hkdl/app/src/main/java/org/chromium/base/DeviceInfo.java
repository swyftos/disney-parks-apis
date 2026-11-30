package org.chromium.base;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.FeatureInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.DisplayMetrics;
import internal.org.jni_zero.CalledByNative;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class DeviceInfo {
    private static String b;
    private static Boolean c;
    private static boolean d;
    private static boolean e;
    private static DeviceInfo f;
    private static final Object g = new Object();
    private final IDeviceInfo a;

    interface a {
        void a(String str, boolean z, boolean z2, boolean z3, boolean z4, int i, boolean z5, boolean z6);
    }

    private DeviceInfo() {
        boolean zHasSystemFeature;
        int i;
        FeatureInfo[] systemAvailableFeatures;
        IDeviceInfo iDeviceInfo = new IDeviceInfo();
        this.a = iDeviceInfo;
        d = true;
        PackageInfo packageInfoC = r.c("com.google.android.gms", 0);
        iDeviceInfo.a = packageInfoC != null ? String.valueOf(c(packageInfoC)) : "gms versionCode not available.";
        String str = b;
        if (str != null) {
            iDeviceInfo.a = str;
        }
        Context contextD = g.d();
        PackageManager packageManager = contextD.getPackageManager();
        UiModeManager uiModeManager = (UiModeManager) contextD.getSystemService("uimode");
        iDeviceInfo.e = uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
        try {
            zHasSystemFeature = packageManager.hasSystemFeature("android.hardware.type.automotive");
        } catch (SecurityException e2) {
            n.e("DeviceInfo", "Unable to query for Automotive system feature", e2);
            zHasSystemFeature = false;
        }
        IDeviceInfo iDeviceInfo2 = this.a;
        iDeviceInfo2.b = zHasSystemFeature;
        Boolean bool = c;
        if (bool != null) {
            iDeviceInfo2.b = bool.booleanValue();
        }
        this.a.c = (ll0.a.i && packageManager.hasSystemFeature("android.hardware.type.pc")) || e.c().e("force-desktop-android");
        IDeviceInfo iDeviceInfo3 = this.a;
        iDeviceInfo3.d = !iDeviceInfo3.c && Build.VERSION.SDK_INT >= 30 && packageManager.hasSystemFeature("android.hardware.sensor.hinge_angle");
        if (Build.VERSION.SDK_INT >= 33 && (systemAvailableFeatures = packageManager.getSystemAvailableFeatures()) != null) {
            int length = systemAvailableFeatures.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i = 0;
                    break;
                }
                FeatureInfo featureInfo = systemAvailableFeatures[i2];
                if ("android.software.vulkan.deqp.level".equals(featureInfo.name)) {
                    i = featureInfo.version;
                    break;
                }
                i2++;
            }
        } else {
            i = 0;
            break;
        }
        IDeviceInfo iDeviceInfo4 = this.a;
        iDeviceInfo4.f = i;
        iDeviceInfo4.h = a() >= 600;
        this.a.g = packageManager.hasSystemFeature("android.software.xr.api.openxr");
    }

    private static int a() {
        DisplayMetrics displayMetrics = g.d().getResources().getDisplayMetrics();
        return (int) (displayMetrics.widthPixels / displayMetrics.density);
    }

    private static DeviceInfo b() {
        DeviceInfo deviceInfo;
        if (ll0.a.d) {
            return new DeviceInfo();
        }
        synchronized (g) {
            try {
                if (f == null) {
                    f = new DeviceInfo();
                }
                deviceInfo = f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return deviceInfo;
    }

    public static long c(PackageInfo packageInfo) {
        return packageInfo.getLongVersionCode();
    }

    public static void d(IDeviceInfo iDeviceInfo) {
        h.b().a(iDeviceInfo.a, iDeviceInfo.e, iDeviceInfo.b, iDeviceInfo.d, iDeviceInfo.c, iDeviceInfo.f, e ? true : iDeviceInfo.g, iDeviceInfo.h);
    }

    @CalledByNative
    private static void nativeReadyForFields() {
        d(b().a);
    }
}
