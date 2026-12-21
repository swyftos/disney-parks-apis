package com.google.ar.core;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.ar.core.annotations.UsedByNative;
import com.google.ar.core.exceptions.ResourceExhaustedException;
import com.google.ar.core.exceptions.UnavailableApkTooOldException;
import com.google.ar.core.exceptions.UnavailableArcoreNotInstalledException;
import com.google.ar.core.exceptions.UnavailableDeviceNotCompatibleException;
import com.google.ar.core.exceptions.UnavailableSdkTooOldException;
import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@UsedByNative("arcoreapk.cc")
@Instrumented
final class ArCoreApkJniAdapter {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final Map b;

    static {
        HashMap map = new HashMap();
        b = map;
        map.put(IllegalArgumentException.class, Integer.valueOf(ah.ERROR_INVALID_ARGUMENT.G));
        map.put(ResourceExhaustedException.class, Integer.valueOf(ah.ERROR_RESOURCE_EXHAUSTED.G));
        map.put(UnavailableArcoreNotInstalledException.class, Integer.valueOf(ah.UNAVAILABLE_ARCORE_NOT_INSTALLED.G));
        map.put(UnavailableDeviceNotCompatibleException.class, Integer.valueOf(ah.UNAVAILABLE_DEVICE_NOT_COMPATIBLE.G));
        map.put(UnavailableApkTooOldException.class, Integer.valueOf(ah.UNAVAILABLE_APK_TOO_OLD.G));
        map.put(UnavailableSdkTooOldException.class, Integer.valueOf(ah.UNAVAILABLE_SDK_TOO_OLD.G));
        map.put(UnavailableUserDeclinedInstallationException.class, Integer.valueOf(ah.UNAVAILABLE_USER_DECLINED_INSTALLATION.G));
    }

    private ArCoreApkJniAdapter() {
    }

    private static int b(Throwable th) {
        LogInstrumentation.e("ARCore-ArCoreApkJniAdap", "Exception details:", th);
        Map map = b;
        Class<?> cls = th.getClass();
        return map.containsKey(cls) ? ((Integer) map.get(cls)).intValue() : ah.ERROR_FATAL.G;
    }

    @UsedByNative("arcoreapk.cc")
    static int checkAvailability(Context context) {
        try {
            return ArCoreApk.getInstance().checkAvailability(context).nativeCode;
        } catch (Throwable th) {
            b(th);
            return ArCoreApk.Availability.UNKNOWN_ERROR.nativeCode;
        }
    }

    @UsedByNative("arcoreapk.cc")
    static void checkAvailabilityAsync(Context context, final long j, final long j2) {
        final Consumer<ArCoreApk.Availability> consumer = new Consumer() { // from class: com.google.ar.core.m
            @Override // java.util.function.Consumer
            public final /* synthetic */ void accept(Object obj) {
                ArCoreApkJniAdapter.nativeInvokeAvailabilityCallback(j, j2, ((ArCoreApk.Availability) obj).nativeCode);
            }
        };
        try {
            ArCoreApk.getInstance().checkAvailabilityAsync(context, consumer);
        } catch (Throwable th) {
            b(th);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.google.ar.core.l
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    int i = ArCoreApkJniAdapter.$r8$clinit;
                    consumer.accept(ArCoreApk.Availability.UNKNOWN_ERROR);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeInvokeAvailabilityCallback(long j, long j2, int i);

    @UsedByNative("arcoreapk.cc")
    static int requestInstall(Activity activity, boolean z, int[] iArr) throws UnavailableUserDeclinedInstallationException, UnavailableDeviceNotCompatibleException {
        try {
            iArr[0] = ArCoreApk.getInstance().requestInstall(activity, z).nativeCode;
            return ah.SUCCESS.G;
        } catch (Throwable th) {
            return b(th);
        }
    }

    @UsedByNative("arcoreapk.cc")
    static int requestInstallCustom(Activity activity, boolean z, int i, int i2, int[] iArr) throws UnavailableUserDeclinedInstallationException, UnavailableDeviceNotCompatibleException {
        try {
            iArr[0] = ArCoreApk.getInstance().requestInstall(activity, z, ArCoreApk.InstallBehavior.forNumber(i), ArCoreApk.UserMessageType.forNumber(i2)).nativeCode;
            return ah.SUCCESS.G;
        } catch (Throwable th) {
            return b(th);
        }
    }
}
