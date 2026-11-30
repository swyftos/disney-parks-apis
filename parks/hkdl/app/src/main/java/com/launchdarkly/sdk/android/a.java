package com.launchdarkly.sdk.android;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Bundle;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
final class a implements o1 {
    private final Application a;
    private final x1 b;
    private final ff0.c c;
    private final c d;
    private final Application.ActivityLifecycleCallbacks e;
    private final CopyOnWriteArrayList<o1.a> f = new CopyOnWriteArrayList<>();
    private final CopyOnWriteArrayList<o1.b> g = new CopyOnWriteArrayList<>();
    private final AtomicBoolean h;
    private volatile boolean i;

    /* JADX INFO: Access modifiers changed from: private */
    final class b implements Application.ActivityLifecycleCallbacks {
        private volatile ScheduledFuture<?> a;

        private b() {
            this.a = null;
        }

        public static /* synthetic */ void a(b bVar) {
            if (a.this.i && a.this.h.getAndSet(false)) {
                a.this.c.a("went background");
                Iterator it = a.this.g.iterator();
                while (it.hasNext()) {
                    ((o1.b) it.next()).a(false);
                }
            }
        }

        public static /* synthetic */ void b(b bVar) {
            Iterator it = a.this.g.iterator();
            while (it.hasNext()) {
                ((o1.b) it.next()).a(true);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (a.this.h.get()) {
                a.this.i = true;
                if (this.a != null) {
                    this.a.cancel(false);
                }
                a.this.c.a("activity paused; waiting to see if another activity resumes");
                this.a = a.this.b.X1(new Runnable() { // from class: com.launchdarkly.sdk.android.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.b.a(this.a);
                    }
                }, 500L);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            a.this.i = false;
            if (a.this.h.getAndSet(true)) {
                a.this.c.a("activity resumed while already in foreground");
            } else {
                a.this.c.a("activity resumed, we are now in foreground");
                a.this.b.X1(new Runnable() { // from class: com.launchdarkly.sdk.android.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.b.b(this.a);
                    }
                }, 0L);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    private final class c extends BroadcastReceiver {
        private boolean a;
        private boolean b;

        private c() {
            this.a = false;
            this.b = false;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                synchronized (this) {
                    try {
                        boolean zC2 = a.this.c2();
                        if (this.a && this.b == zC2) {
                            return;
                        }
                        this.a = true;
                        this.b = zC2;
                        Iterator it = a.this.f.iterator();
                        while (it.hasNext()) {
                            ((o1.a) it.next()).onConnectivityChanged(zC2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    interface d {
        boolean a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(Application application, x1 x1Var, ff0.c cVar) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.h = atomicBoolean;
        this.i = true;
        this.a = application;
        this.b = x1Var;
        this.c = cVar;
        c cVar2 = new c();
        this.d = cVar2;
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        if (Build.VERSION.SDK_INT >= 33) {
            application.registerReceiver(cVar2, intentFilter, 4);
        } else {
            application.registerReceiver(cVar2, intentFilter);
        }
        if (application instanceof d) {
            atomicBoolean.set(((d) application).a());
        } else {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            int i = runningAppProcessInfo.importance;
            atomicBoolean.set(i == 100 || i == 200);
        }
        b bVar = new b();
        this.e = bVar;
        application.registerActivityLifecycleCallbacks(bVar);
    }

    @Override // com.launchdarkly.sdk.android.o1
    public void U(o1.b bVar) {
        this.g.remove(bVar);
    }

    @Override // com.launchdarkly.sdk.android.o1
    public void Z1(o1.a aVar) {
        this.f.add(aVar);
    }

    @Override // com.launchdarkly.sdk.android.o1
    public boolean c2() {
        NetworkCapabilities networkCapabilities;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.a.getSystemService("connectivity");
            Network activeNetwork = connectivityManager.getActiveNetwork();
            return (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || (!networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(0) && !networkCapabilities.hasTransport(3) && !networkCapabilities.hasTransport(2) && !networkCapabilities.hasTransport(4))) ? false : true;
        } catch (SecurityException unused) {
            return true;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f.clear();
        this.g.clear();
        try {
            this.a.unregisterReceiver(this.d);
        } catch (IllegalArgumentException unused) {
        }
        this.a.unregisterActivityLifecycleCallbacks(this.e);
    }

    @Override // com.launchdarkly.sdk.android.o1
    public void e1(o1.b bVar) {
        this.g.add(bVar);
    }

    @Override // com.launchdarkly.sdk.android.o1
    public File g() {
        return this.a.getCacheDir();
    }

    @Override // com.launchdarkly.sdk.android.o1
    public void r0(o1.a aVar) {
        this.f.remove(aVar);
    }

    @Override // com.launchdarkly.sdk.android.o1
    public boolean u0() {
        return this.h.get();
    }
}
