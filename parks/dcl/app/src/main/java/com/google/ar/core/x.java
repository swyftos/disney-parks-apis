package com.google.ar.core;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.ServiceConnection;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import com.google.ar.core.exceptions.FatalException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;

/* JADX INFO: compiled from: InstallService.java */
/* JADX INFO: loaded from: classes6.dex */
@Instrumented
final class x {
    private final Queue a;
    private Context b;
    private com.google.ar.core.dependencies.h c;
    private final ServiceConnection d;
    private BroadcastReceiver e;
    private Context f;
    private PackageInstaller g;
    private PackageInstaller.SessionCallback h;
    private volatile int i;

    x() {
    }

    x(byte[] bArr) {
        this();
        this.a = new ArrayDeque();
        this.i = 1;
        this.d = new y(this);
    }

    static /* synthetic */ Bundle k() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("package.name", "com.google.ar.core");
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final synchronized void d(IBinder iBinder) {
        com.google.ar.core.dependencies.h hVarB = com.google.ar.core.dependencies.g.b(iBinder);
        LogInstrumentation.i("ARCore-InstallService", "Install service connected");
        this.c = hVarB;
        this.i = 3;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final synchronized void e() {
        LogInstrumentation.i("ARCore-InstallService", "Install service disconnected");
        this.i = 1;
        this.c = null;
    }

    private static void o(Activity activity, v vVar) {
        boolean z;
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.google.ar.core"));
            k kVarA = k.a();
            Iterator<ResolveInfo> it = activity.getPackageManager().queryIntentActivities(intent, 65536).iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (activityInfo != null && activityInfo.name.equals("com.sec.android.app.samsungapps.MainForChina")) {
                    z = true;
                    kVarA.b = !z;
                    activity.startActivity(intent);
                }
            }
            z = false;
            kVarA.b = !z;
            activity.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            vVar.b(new FatalException("Failed to launch installer.", e));
        }
    }

    private static void p(Activity activity, Bundle bundle, v vVar) {
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("resolution.intent");
        if (pendingIntent == null) {
            LogInstrumentation.e("ARCore-InstallService", "Did not get pending intent.");
            vVar.b(new FatalException("Installation intent failed to unparcel."));
        } else {
            try {
                activity.startIntentSenderForResult(pendingIntent.getIntentSender(), 1234, new Intent(activity, activity.getClass()), 0, 0, 0);
            } catch (IntentSender.SendIntentException e) {
                vVar.b(new FatalException("Installation Intent failed", e));
            }
        }
    }

    public final synchronized void a(Context context) {
        this.b = context;
        if (context.bindService(new Intent("com.google.android.play.core.install.BIND_INSTALL_SERVICE").setPackage("com.android.vending"), this.d, 1)) {
            this.i = 2;
            return;
        }
        this.i = 1;
        this.b = null;
        LogInstrumentation.w("ARCore-InstallService", "bindService returned false.");
        context.unbindService(this.d);
    }

    public final synchronized void c(Context context, h hVar) {
        try {
            n(new aa(this, context, hVar));
        } catch (ag unused) {
            LogInstrumentation.e("ARCore-InstallService", "Play Store install service could not be bound.");
            hVar.a(ArCoreApk.Availability.UNKNOWN_ERROR);
        }
    }

    final /* synthetic */ com.google.ar.core.dependencies.h f() {
        return this.c;
    }

    final /* synthetic */ PackageInstaller g() {
        return this.g;
    }

    @SuppressLint({"UnprotectedReceiver"})
    public final void h(Activity activity, v vVar) {
        if (this.h == null) {
            try {
                this.g = activity.getPackageManager().getPackageInstaller();
                ab abVar = new ab(this, vVar);
                this.h = abVar;
                this.g.registerSessionCallback(abVar);
            } catch (NullPointerException unused) {
                vVar.b(new FatalException("Unable to obtain Android PackageInstaller; is this a Play Instant App?"));
            }
        }
        if (this.e == null) {
            ac acVar = new ac(vVar);
            this.e = acVar;
            this.f = activity;
            if (Build.VERSION.SDK_INT >= 33) {
                activity.registerReceiver(acVar, new IntentFilter("com.google.android.play.core.install.ACTION_INSTALL_STATUS"), 2);
            } else {
                activity.registerReceiver(acVar, new IntentFilter("com.google.android.play.core.install.ACTION_INSTALL_STATUS"));
            }
        }
        try {
            n(new af(this, activity, vVar));
        } catch (ag unused2) {
            LogInstrumentation.w("ARCore-InstallService", "requestInstall bind failed, launching fullscreen.");
            o(activity, vVar);
        }
    }

    final /* synthetic */ void i(Activity activity, v vVar) {
        o(activity, vVar);
    }

    final /* synthetic */ void j(Activity activity, Bundle bundle, v vVar) {
        p(activity, bundle, vVar);
    }

    private final synchronized void n(Runnable runnable) throws ag {
        int i = this.i;
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        }
        if (i2 == 0) {
            throw new ag();
        }
        if (i2 == 1) {
            this.a.offer(runnable);
        } else {
            if (i2 != 2) {
                return;
            }
            runnable.run();
        }
    }

    public final synchronized void b() {
        try {
            int i = this.i;
            int i2 = i - 1;
            if (i == 0) {
                throw null;
            }
            if (i2 == 1 || i2 == 2) {
                this.b.unbindService(this.d);
                this.b = null;
                this.i = 1;
            }
            BroadcastReceiver broadcastReceiver = this.e;
            if (broadcastReceiver != null) {
                this.f.unregisterReceiver(broadcastReceiver);
            }
            PackageInstaller.SessionCallback sessionCallback = this.h;
            if (sessionCallback != null) {
                this.g.unregisterSessionCallback(sessionCallback);
                this.h = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
