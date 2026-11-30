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

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Instrumented
final class o0 {
    private final Queue a;
    private Context b;
    private com.google.ar.core.dependencies.h c;
    private final ServiceConnection d;
    private BroadcastReceiver e;
    private Context f;
    private PackageInstaller g;
    private PackageInstaller.SessionCallback h;
    private volatile int i;

    o0() {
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

    private final synchronized void n(Runnable runnable) throws h {
        int i = this.i;
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        }
        if (i2 == 0) {
            throw new h();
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

    private static void o(Activity activity, m0 m0Var) {
        boolean z;
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.google.ar.core"));
            b0 b0VarA = b0.a();
            Iterator<ResolveInfo> it = activity.getPackageManager().queryIntentActivities(intent, ImageMetadata.CONTROL_AE_ANTIBANDING_MODE).iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (activityInfo != null && activityInfo.name.equals("com.sec.android.app.samsungapps.MainForChina")) {
                    z = true;
                    b0VarA.d = !z;
                    activity.startActivity(intent);
                }
            }
            z = false;
            b0VarA.d = !z;
            activity.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            m0Var.b(new FatalException("Failed to launch installer.", e));
        }
    }

    private static void p(Activity activity, Bundle bundle, m0 m0Var) {
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("resolution.intent");
        if (pendingIntent == null) {
            LogInstrumentation.e("ARCore-InstallService", "Did not get pending intent.");
            m0Var.b(new FatalException("Installation intent failed to unparcel."));
        } else {
            try {
                activity.startIntentSenderForResult(pendingIntent.getIntentSender(), 1234, new Intent(activity, activity.getClass()), 0, 0, 0);
            } catch (IntentSender.SendIntentException e) {
                m0Var.b(new FatalException("Installation Intent failed", e));
            }
        }
    }

    public final synchronized void a(Context context) {
        this.b = context;
        Intent intent = new Intent("com.google.android.play.core.install.BIND_INSTALL_SERVICE").setPackage("com.android.vending");
        ServiceConnection serviceConnection = this.d;
        if (context.bindService(intent, serviceConnection, 1)) {
            this.i = 2;
            return;
        }
        this.i = 1;
        this.b = null;
        LogInstrumentation.w("ARCore-InstallService", "bindService returned false.");
        context.unbindService(serviceConnection);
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

    public final synchronized void c(Context context, y yVar) {
        try {
            n(new b(this, context, yVar));
        } catch (h unused) {
            LogInstrumentation.e("ARCore-InstallService", "Play Store install service could not be bound.");
            yVar.a(ArCoreApk.Availability.UNKNOWN_ERROR);
        }
    }

    final /* synthetic */ com.google.ar.core.dependencies.h f() {
        return this.c;
    }

    final /* synthetic */ PackageInstaller g() {
        return this.g;
    }

    @SuppressLint({"UnprotectedReceiver"})
    public final void h(Activity activity, m0 m0Var) {
        if (this.h == null) {
            try {
                this.g = activity.getPackageManager().getPackageInstaller();
                c cVar = new c(this, m0Var);
                this.h = cVar;
                this.g.registerSessionCallback(cVar);
            } catch (NullPointerException unused) {
                m0Var.b(new FatalException("Unable to obtain Android PackageInstaller; is this a Play Instant App?"));
            }
        }
        if (this.e == null) {
            d dVar = new d(m0Var);
            this.e = dVar;
            this.f = activity;
            if (Build.VERSION.SDK_INT >= 33) {
                activity.registerReceiver(dVar, new IntentFilter("com.google.android.play.core.install.ACTION_INSTALL_STATUS"), 2);
            } else {
                activity.registerReceiver(dVar, new IntentFilter("com.google.android.play.core.install.ACTION_INSTALL_STATUS"));
            }
        }
        try {
            n(new g(this, activity, m0Var));
        } catch (h unused2) {
            LogInstrumentation.w("ARCore-InstallService", "requestInstall bind failed, launching fullscreen.");
            o(activity, m0Var);
        }
    }

    final /* synthetic */ void i(Activity activity, m0 m0Var) {
        o(activity, m0Var);
    }

    final /* synthetic */ void j(Activity activity, Bundle bundle, m0 m0Var) {
        p(activity, bundle, m0Var);
    }

    o0(byte[] bArr) {
        this();
        this.a = new ArrayDeque();
        this.i = 1;
        this.d = new p0(this);
    }
}
