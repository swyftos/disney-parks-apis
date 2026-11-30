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

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@UsedByNative("arcoreapk.cc")
@Instrumented
final class ArCoreApkJniAdapter {
    private static final Map a;
    public static final /* synthetic */ int b = 0;

    static {
        HashMap map = new HashMap();
        a = map;
        map.put(IllegalArgumentException.class, Integer.valueOf(i.ERROR_INVALID_ARGUMENT.G));
        map.put(ResourceExhaustedException.class, Integer.valueOf(i.ERROR_RESOURCE_EXHAUSTED.G));
        map.put(UnavailableArcoreNotInstalledException.class, Integer.valueOf(i.UNAVAILABLE_ARCORE_NOT_INSTALLED.G));
        map.put(UnavailableDeviceNotCompatibleException.class, Integer.valueOf(i.UNAVAILABLE_DEVICE_NOT_COMPATIBLE.G));
        map.put(UnavailableApkTooOldException.class, Integer.valueOf(i.UNAVAILABLE_APK_TOO_OLD.G));
        map.put(UnavailableSdkTooOldException.class, Integer.valueOf(i.UNAVAILABLE_SDK_TOO_OLD.G));
        map.put(UnavailableUserDeclinedInstallationException.class, Integer.valueOf(i.UNAVAILABLE_USER_DECLINED_INSTALLATION.G));
    }

    private ArCoreApkJniAdapter() {
    }

    private static int b(Throwable th) {
        LogInstrumentation.e("ARCore-ArCoreApkJniAdap", "Exception details:", th);
        Map map = a;
        Class<?> cls = th.getClass();
        return map.containsKey(cls) ? ((Integer) map.get(cls)).intValue() : i.ERROR_FATAL.G;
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
        final Consumer<ArCoreApk.Availability> consumer = new Consumer() { // from class: com.google.ar.core.c0
            @Override // java.util.function.Consumer
            public final /* synthetic */ void accept(Object obj) {
                ArCoreApkJniAdapter.nativeInvokeAvailabilityCallback(j, j2, ((ArCoreApk.Availability) obj).nativeCode);
            }
        };
        try {
            ArCoreApk.getInstance().checkAvailabilityAsync(context, consumer);
        } catch (Throwable th) {
            b(th);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.google.ar.core.b0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    int i = ArCoreApkJniAdapter.b;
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
            return i.SUCCESS.G;
        } catch (Throwable th) {
            return b(th);
        }
    }

    @UsedByNative("arcoreapk.cc")
    static int requestInstallCustom(Activity activity, boolean z, int i, int i2, int[] iArr) throws UnavailableUserDeclinedInstallationException, UnavailableDeviceNotCompatibleException {
        try {
            iArr[0] = ArCoreApk.getInstance().requestInstall(activity, z, ArCoreApk.InstallBehavior.forNumber(i), ArCoreApk.UserMessageType.forNumber(i2)).nativeCode;
            return i.SUCCESS.G;
        } catch (Throwable th) {
            return b(th);
        }
    }
}
