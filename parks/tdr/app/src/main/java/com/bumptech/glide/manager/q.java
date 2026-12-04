package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: SingletonConnectivityReceiver.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile q f16022d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f16023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set<com.bumptech.glide.manager.b.a> f16024b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16025c;

    /* JADX INFO: compiled from: SingletonConnectivityReceiver.java */
    class a implements R3.f.b<ConnectivityManager> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f16026a;

        a(Context context) {
            this.f16026a = context;
        }

        @Override // R3.f.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.f16026a.getSystemService("connectivity");
        }
    }

    /* JADX INFO: compiled from: SingletonConnectivityReceiver.java */
    class b implements com.bumptech.glide.manager.b.a {
        b() {
        }

        @Override // com.bumptech.glide.manager.b.a
        public void a(boolean z4) {
            ArrayList arrayList;
            R3.l.b();
            synchronized (q.this) {
                arrayList = new ArrayList(q.this.f16024b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((com.bumptech.glide.manager.b.a) it.next()).a(z4);
            }
        }
    }

    /* JADX INFO: compiled from: SingletonConnectivityReceiver.java */
    private interface c {
        boolean a();

        void b();
    }

    /* JADX INFO: compiled from: SingletonConnectivityReceiver.java */
    private static final class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f16029a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.bumptech.glide.manager.b.a f16030b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final R3.f.b<ConnectivityManager> f16031c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ConnectivityManager.NetworkCallback f16032d = new a();

        /* JADX INFO: compiled from: SingletonConnectivityReceiver.java */
        class a extends ConnectivityManager.NetworkCallback {

            /* JADX INFO: renamed from: com.bumptech.glide.manager.q$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SingletonConnectivityReceiver.java */
            class RunnableC0160a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ boolean f16034a;

                RunnableC0160a(boolean z4) {
                    this.f16034a = z4;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.a(this.f16034a);
                }
            }

            a() {
            }

            private void b(boolean z4) {
                R3.l.w(new RunnableC0160a(z4));
            }

            void a(boolean z4) {
                R3.l.b();
                d dVar = d.this;
                boolean z5 = dVar.f16029a;
                dVar.f16029a = z4;
                if (z5 != z4) {
                    dVar.f16030b.a(z4);
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                b(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                b(false);
            }
        }

        d(R3.f.b<ConnectivityManager> bVar, com.bumptech.glide.manager.b.a aVar) {
            this.f16031c = bVar;
            this.f16030b = aVar;
        }

        @Override // com.bumptech.glide.manager.q.c
        @SuppressLint({"MissingPermission"})
        public boolean a() {
            this.f16029a = this.f16031c.get().getActiveNetwork() != null;
            try {
                this.f16031c.get().registerDefaultNetworkCallback(this.f16032d);
                return true;
            } catch (RuntimeException e5) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register callback", e5);
                }
                return false;
            }
        }

        @Override // com.bumptech.glide.manager.q.c
        public void b() {
            this.f16031c.get().unregisterNetworkCallback(this.f16032d);
        }
    }

    private q(Context context) {
        this.f16023a = new d(R3.f.a(new a(context)), new b());
    }

    static q a(Context context) {
        if (f16022d == null) {
            synchronized (q.class) {
                try {
                    if (f16022d == null) {
                        f16022d = new q(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f16022d;
    }

    private void b() {
        if (this.f16025c || this.f16024b.isEmpty()) {
            return;
        }
        this.f16025c = this.f16023a.a();
    }

    private void c() {
        if (this.f16025c && this.f16024b.isEmpty()) {
            this.f16023a.b();
            this.f16025c = false;
        }
    }

    synchronized void d(com.bumptech.glide.manager.b.a aVar) {
        this.f16024b.add(aVar);
        b();
    }

    synchronized void e(com.bumptech.glide.manager.b.a aVar) {
        this.f16024b.remove(aVar);
        c();
    }
}
