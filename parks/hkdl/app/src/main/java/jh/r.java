package jh;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class r {
    private static volatile r d;
    private final c a;
    final Set<jh.b.a> b = new HashSet();
    private boolean c;

    class a implements ph.f.b<ConnectivityManager> {
        final /* synthetic */ Context a;

        a(Context context) {
            this.a = context;
        }

        @Override // ph.f.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.a.getSystemService("connectivity");
        }
    }

    class b implements jh.b.a {
        b() {
        }

        @Override // jh.b.a
        public void onConnectivityChanged(boolean z) {
            ArrayList arrayList;
            ph.l.a();
            synchronized (r.this) {
                arrayList = new ArrayList(r.this.b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((jh.b.a) it.next()).onConnectivityChanged(z);
            }
        }
    }

    private interface c {
        void a();

        boolean b();
    }

    @Instrumented
    private static final class d implements c {
        boolean a;
        final jh.b.a b;
        private final ph.f.b<ConnectivityManager> c;
        private final ConnectivityManager.NetworkCallback d = new a();

        class a extends ConnectivityManager.NetworkCallback {

            /* JADX INFO: renamed from: jh.r$d$a$a, reason: collision with other inner class name */
            class RunnableC0196a implements Runnable {
                final /* synthetic */ boolean a;

                RunnableC0196a(boolean z) {
                    this.a = z;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.a(this.a);
                }
            }

            a() {
            }

            private void b(boolean z) {
                ph.l.v(new RunnableC0196a(z));
            }

            void a(boolean z) {
                ph.l.a();
                d dVar = d.this;
                boolean z2 = dVar.a;
                dVar.a = z;
                if (z2 != z) {
                    dVar.b.onConnectivityChanged(z);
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

        d(ph.f.b<ConnectivityManager> bVar, jh.b.a aVar) {
            this.c = bVar;
            this.b = aVar;
        }

        @Override // jh.r.c
        public void a() {
            this.c.get().unregisterNetworkCallback(this.d);
        }

        @Override // jh.r.c
        @SuppressLint({"MissingPermission"})
        public boolean b() {
            this.a = this.c.get().getActiveNetwork() != null;
            try {
                this.c.get().registerDefaultNetworkCallback(this.d);
                return true;
            } catch (RuntimeException e) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    LogInstrumentation.w("ConnectivityMonitor", "Failed to register callback", e);
                }
                return false;
            }
        }
    }

    private r(Context context) {
        this.a = new d(ph.f.a(new a(context)), new b());
    }

    static r a(Context context) {
        if (d == null) {
            synchronized (r.class) {
                try {
                    if (d == null) {
                        d = new r(context.getApplicationContext());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return d;
    }

    private void b() {
        if (this.c || this.b.isEmpty()) {
            return;
        }
        this.c = this.a.b();
    }

    private void c() {
        if (this.c && this.b.isEmpty()) {
            this.a.a();
            this.c = false;
        }
    }

    synchronized void d(jh.b.a aVar) {
        this.b.add(aVar);
        b();
    }

    synchronized void e(jh.b.a aVar) {
        this.b.remove(aVar);
        c();
    }
}
