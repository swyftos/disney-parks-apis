package com.google.ar.core;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.google.ar.core.exceptions.FatalException;
import com.google.ar.core.exceptions.UnavailableDeviceNotCompatibleException;
import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Objects;
import java.util.function.Consumer;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Instrumented
final class a0 extends ArCoreApk {
    private static final a0 m = new a0();
    Exception b;
    private boolean c;
    private int e;
    private long f;
    private ArCoreApk.Availability g;
    private boolean h;
    private n0 i;
    private boolean j;
    private boolean k;
    private int l;
    private final Handler a = new Handler(Looper.getMainLooper());
    boolean d = true;

    a0() {
    }

    public static a0 a() {
        return m;
    }

    private final void h(Context context, x xVar) {
        ArCoreApk.Availability availability;
        if (!j()) {
            xVar.a(ArCoreApk.Availability.UNSUPPORTED_DEVICE_NOT_CAPABLE);
            return;
        }
        try {
            if (d(context)) {
                c();
                try {
                    availability = k.a(context) != null ? ArCoreApk.Availability.SUPPORTED_APK_TOO_OLD : ArCoreApk.Availability.SUPPORTED_INSTALLED;
                } catch (UnavailableDeviceNotCompatibleException unused) {
                    availability = ArCoreApk.Availability.UNSUPPORTED_DEVICE_NOT_CAPABLE;
                } catch (UnavailableUserDeclinedInstallationException | RuntimeException unused2) {
                    availability = ArCoreApk.Availability.UNKNOWN_ERROR;
                }
                xVar.a(availability);
                return;
            }
            if (k(context) != -1) {
                xVar.a(ArCoreApk.Availability.SUPPORTED_APK_TOO_OLD);
            } else if (i(context)) {
                xVar.a(ArCoreApk.Availability.SUPPORTED_NOT_INSTALLED);
            } else {
                b(context).c(context, xVar);
            }
        } catch (FatalException e) {
            LogInstrumentation.e("ARCore-ArCoreApk", "Error while checking app details and ARCore status", e);
            xVar.a(ArCoreApk.Availability.UNKNOWN_ERROR);
        }
    }

    private final boolean i(Context context) {
        l(context);
        return this.k;
    }

    private static boolean j() {
        return true;
    }

    private static int k(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.ar.core", 4);
            int i = packageInfo.versionCode;
            if (i != 0) {
                return i;
            }
            ServiceInfo[] serviceInfoArr = packageInfo.services;
            return (serviceInfoArr == null || serviceInfoArr.length == 0) ? -1 : 0;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    private final synchronized void l(Context context) {
        if (this.j) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        String packageName = context.getPackageName();
        try {
            Bundle bundle = packageManager.getApplicationInfo(packageName, 128).metaData;
            if (!bundle.containsKey("com.google.ar.core")) {
                throw new FatalException("Application manifest must contain meta-data com.google.ar.core");
            }
            String string = bundle.getString("com.google.ar.core");
            Objects.requireNonNull(string);
            this.k = string.equals("required");
            if (!bundle.containsKey("com.google.ar.core.min_apk_version")) {
                throw new FatalException("Application manifest must contain meta-data com.google.ar.core.min_apk_version");
            }
            this.l = bundle.getInt("com.google.ar.core.min_apk_version");
            try {
                ActivityInfo[] activityInfoArr = packageManager.getPackageInfo(packageName, 1).activities;
                String canonicalName = InstallActivity.class.getCanonicalName();
                for (ActivityInfo activityInfo : activityInfoArr) {
                    if (canonicalName.equals(activityInfo.name)) {
                        this.j = true;
                        return;
                    }
                }
                StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 43);
                sb.append("Application manifest must contain activity ");
                sb.append(canonicalName);
                throw new FatalException(sb.toString());
            } catch (PackageManager.NameNotFoundException e) {
                throw new FatalException("Could not load application package info", e);
            }
        } catch (PackageManager.NameNotFoundException e2) {
            throw new FatalException("Could not load application package metadata", e2);
        }
    }

    private static final ArCoreApk.InstallStatus m(Activity activity) throws UnavailableUserDeclinedInstallationException, UnavailableDeviceNotCompatibleException {
        PendingIntent pendingIntentA = k.a(activity);
        if (pendingIntentA != null) {
            try {
                LogInstrumentation.i("ARCore-ArCoreApk", "Starting setup activity");
                activity.startIntentSender(pendingIntentA.getIntentSender(), null, 0, 0, 0, Build.VERSION.SDK_INT > 33 ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null);
                return ArCoreApk.InstallStatus.INSTALL_REQUESTED;
            } catch (IntentSender.SendIntentException | RuntimeException e) {
                LogInstrumentation.w("ARCore-ArCoreApk", "Setup activity launch failed", e);
            }
        }
        return ArCoreApk.InstallStatus.INSTALLED;
    }

    final synchronized n0 b(Context context) {
        try {
            if (this.i == null) {
                n0 n0Var = new n0(null);
                n0Var.a(context.getApplicationContext());
                this.i = n0Var;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.i;
    }

    final synchronized void c() {
        try {
            if (this.b == null) {
                this.e = 0;
            }
            this.c = false;
            n0 n0Var = this.i;
            if (n0Var != null) {
                n0Var.b();
                this.i = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.ar.core.ArCoreApk
    public final ArCoreApk.Availability checkAvailability(Context context) {
        synchronized (this) {
            try {
                ArCoreApk.Availability availability = this.g;
                if (availability == null || availability.isUnknown()) {
                    if (!this.h) {
                        this.h = true;
                        h(context, new y(this));
                    }
                }
                ArCoreApk.Availability availability2 = this.g;
                if (availability2 != null) {
                    if (!availability2.isUnsupported()) {
                        this.g = null;
                    }
                    return availability2;
                }
                if (this.h) {
                    return ArCoreApk.Availability.UNKNOWN_CHECKING;
                }
                LogInstrumentation.e("ARCore-ArCoreApk", "request not running but result is null?");
                return ArCoreApk.Availability.UNKNOWN_ERROR;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.ar.core.ArCoreApk
    public final void checkAvailabilityAsync(Context context, Consumer<ArCoreApk.Availability> consumer) {
        h(context, new z(this, consumer));
    }

    final boolean d(Context context) {
        l(context);
        return k(context) == 0 || k(context) >= this.l;
    }

    final /* synthetic */ Handler e() {
        return this.a;
    }

    final /* synthetic */ void f(ArCoreApk.Availability availability) {
        this.g = availability;
    }

    final /* synthetic */ void g() {
        this.h = false;
    }

    @Override // com.google.ar.core.ArCoreApk
    public final ArCoreApk.InstallStatus requestInstall(Activity activity, boolean z) throws UnavailableUserDeclinedInstallationException, UnavailableDeviceNotCompatibleException {
        return requestInstall(activity, z, i(activity) ? ArCoreApk.InstallBehavior.REQUIRED : ArCoreApk.InstallBehavior.OPTIONAL, i(activity) ? ArCoreApk.UserMessageType.APPLICATION : ArCoreApk.UserMessageType.USER_ALREADY_INFORMED);
    }

    @Override // com.google.ar.core.ArCoreApk
    public final ArCoreApk.InstallStatus requestInstall(Activity activity, boolean z, ArCoreApk.InstallBehavior installBehavior, ArCoreApk.UserMessageType userMessageType) throws UnavailableUserDeclinedInstallationException, UnavailableDeviceNotCompatibleException {
        if (j()) {
            if (d(activity)) {
                c();
                return m(activity);
            }
            if (!this.c) {
                Exception exc = this.b;
                if (exc != null) {
                    if (z) {
                        LogInstrumentation.w("ARCore-ArCoreApk", "Clearing previous failure: ", exc);
                        this.b = null;
                    } else {
                        if (!(exc instanceof UnavailableDeviceNotCompatibleException)) {
                            if (!(exc instanceof UnavailableUserDeclinedInstallationException)) {
                                if (exc instanceof RuntimeException) {
                                    LogInstrumentation.e("ARCore-ArCoreApk", "Throwing RuntimeException.");
                                    throw ((RuntimeException) exc);
                                }
                                throw new RuntimeException("Unexpected exception type", exc);
                            }
                            LogInstrumentation.e("ARCore-ArCoreApk", "Throwing UnavailableUserDeclinedInstallationException");
                            throw ((UnavailableUserDeclinedInstallationException) exc);
                        }
                        LogInstrumentation.e("ARCore-ArCoreApk", "Throwing UnavailableDeviceNotCompatibleException");
                        throw ((UnavailableDeviceNotCompatibleException) exc);
                    }
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (jUptimeMillis - this.f > 5000) {
                    this.e = 0;
                }
                int i = this.e + 1;
                this.e = i;
                this.f = jUptimeMillis;
                if (i <= 2) {
                    try {
                        activity.startActivity(new Intent(activity, (Class<?>) InstallActivity.class).putExtra("message", userMessageType).putExtra("behavior", installBehavior));
                        this.c = true;
                        return ArCoreApk.InstallStatus.INSTALL_REQUESTED;
                    } catch (ActivityNotFoundException e) {
                        throw new FatalException("Failed to launch InstallActivity.", e);
                    }
                }
                throw new FatalException("Requesting ARCore installation too rapidly.");
            }
            return ArCoreApk.InstallStatus.INSTALL_REQUESTED;
        }
        throw new UnavailableDeviceNotCompatibleException();
    }
}
