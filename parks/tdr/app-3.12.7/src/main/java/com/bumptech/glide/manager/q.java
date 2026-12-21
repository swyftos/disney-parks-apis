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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile q f25500d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f25501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set<com.bumptech.glide.manager.b.a> f25502b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25503c;

    /* JADX INFO: compiled from: SingletonConnectivityReceiver.java */
    class a implements Q3.f.b<ConnectivityManager> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f25504a;

        a(Context context) {
            this.f25504a = context;
        }

        @Override // Q3.f.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.f25504a.getSystemService("connectivity");
        }
    }

    /* JADX INFO: compiled from: SingletonConnectivityReceiver.java */
    class b implements com.bumptech.glide.manager.b.a {
        b() {
        }

        @Override // com.bumptech.glide.manager.b.a
        public void a(boolean z10) {
            ArrayList arrayList;
            Q3.l.b();
            synchronized (q.this) {
                arrayList = new ArrayList(q.this.f25502b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((com.bumptech.glide.manager.b.a) it.next()).a(z10);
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
        boolean f25507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.bumptech.glide.manager.b.a f25508b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Q3.f.b<ConnectivityManager> f25509c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ConnectivityManager.NetworkCallback f25510d = new a();

        /* JADX INFO: compiled from: SingletonConnectivityReceiver.java */
        class a extends ConnectivityManager.NetworkCallback {

            /* JADX INFO: renamed from: com.bumptech.glide.manager.q$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SingletonConnectivityReceiver.java */
            class RunnableC0281a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ boolean f25512a;

                RunnableC0281a(boolean z10) {
                    this.f25512a = z10;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.a(this.f25512a);
                }
            }

            a() {
            }

            private void b(boolean z10) {
                Q3.l.w(new RunnableC0281a(z10));
            }

            void a(boolean z10) {
                Q3.l.b();
                d dVar = d.this;
                boolean z11 = dVar.f25507a;
                dVar.f25507a = z10;
                if (z11 != z10) {
                    dVar.f25508b.a(z10);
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

        d(Q3.f.b<ConnectivityManager> bVar, com.bumptech.glide.manager.b.a aVar) {
            this.f25509c = bVar;
            this.f25508b = aVar;
        }

        @Override // com.bumptech.glide.manager.q.c
        @SuppressLint({"MissingPermission"})
        public boolean a() {
            this.f25507a = this.f25509c.get().getActiveNetwork() != null;
            try {
                this.f25509c.get().registerDefaultNetworkCallback(this.f25510d);
                return true;
            } catch (RuntimeException e10) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register callback", e10);
                }
                return false;
            }
        }

        @Override // com.bumptech.glide.manager.q.c
        public void b() {
            this.f25509c.get().unregisterNetworkCallback(this.f25510d);
        }
    }

    private q(Context context) {
        this.f25501a = new d(Q3.f.a(new a(context)), new b());
    }

    static q a(Context context) {
        if (f25500d == null) {
            synchronized (q.class) {
                try {
                    if (f25500d == null) {
                        f25500d = new q(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f25500d;
    }

    private void b() {
        if (this.f25503c || this.f25502b.isEmpty()) {
            return;
        }
        this.f25503c = this.f25501a.a();
    }

    private void c() {
        if (this.f25503c && this.f25502b.isEmpty()) {
            this.f25501a.b();
            this.f25503c = false;
        }
    }

    synchronized void d(com.bumptech.glide.manager.b.a aVar) {
        this.f25502b.add(aVar);
        b();
    }

    synchronized void e(com.bumptech.glide.manager.b.a aVar) {
        this.f25502b.remove(aVar);
        c();
    }
}
