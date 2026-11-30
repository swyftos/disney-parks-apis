package mh;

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

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class s {
    private static volatile s d;
    private final c a;
    final Set<mh.c.a> b = new HashSet();
    private boolean c;

    class a implements sh.f.b<ConnectivityManager> {
        final /* synthetic */ Context a;

        a(Context context) {
            this.a = context;
        }

        @Override // sh.f.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.a.getSystemService("connectivity");
        }
    }

    class b implements mh.c.a {
        b() {
        }

        @Override // mh.c.a
        public void onConnectivityChanged(boolean z) {
            ArrayList arrayList;
            synchronized (s.this) {
                arrayList = new ArrayList(s.this.b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((mh.c.a) it.next()).onConnectivityChanged(z);
            }
        }
    }

    private interface c {
        boolean a();

        void unregister();
    }

    @Instrumented
    private static final class d implements c {
        boolean a;
        final mh.c.a b;
        private final sh.f.b<ConnectivityManager> c;
        private final ConnectivityManager.NetworkCallback d = new a();

        class a extends ConnectivityManager.NetworkCallback {

            /* JADX INFO: renamed from: mh.s$d$a$a, reason: collision with other inner class name */
            class RunnableC0263a implements Runnable {
                final /* synthetic */ boolean a;

                RunnableC0263a(boolean z) {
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
                sh.l.u(new RunnableC0263a(z));
            }

            void a(boolean z) {
                sh.l.b();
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

        d(sh.f.b<ConnectivityManager> bVar, mh.c.a aVar) {
            this.c = bVar;
            this.b = aVar;
        }

        @Override // mh.s.c
        @SuppressLint({"MissingPermission"})
        public boolean a() {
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

        @Override // mh.s.c
        public void unregister() {
            this.c.get().unregisterNetworkCallback(this.d);
        }
    }

    private s(Context context) {
        this.a = new d(sh.f.a(new a(context)), new b());
    }

    static s a(Context context) {
        if (d == null) {
            synchronized (s.class) {
                try {
                    if (d == null) {
                        d = new s(context.getApplicationContext());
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
        this.c = this.a.a();
    }

    private void c() {
        if (this.c && this.b.isEmpty()) {
            this.a.unregister();
            this.c = false;
        }
    }

    synchronized void d(mh.c.a aVar) {
        this.b.add(aVar);
        b();
    }

    synchronized void e(mh.c.a aVar) {
        this.b.remove(aVar);
        c();
    }
}
