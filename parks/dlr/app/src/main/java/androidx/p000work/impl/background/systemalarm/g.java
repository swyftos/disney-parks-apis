package androidx.p000work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.p000work.a0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import ua.WorkGenerationalId;
import x4.h0;
import zm0.f;
import zm0.k0;
import zm0.m0;
import zm0.o0;
import zm0.t;
import zm0.z;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class g implements f {
    static final String l = a0.i("SystemAlarmDispatcher");
    final Context a;
    final wa.b b;
    private final h0 c;
    private final t d;
    private final o0 e;
    final androidx.p000work.impl.background.systemalarm.b f;
    final List<Intent> g;
    Intent h;
    private c i;
    private z j;
    private final k0 k;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Executor executorC;
            d dVar;
            synchronized (g.this.g) {
                g gVar = g.this;
                gVar.h = gVar.g.get(0);
            }
            Intent intent = g.this.h;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = g.this.h.getIntExtra("KEY_START_ID", 0);
                a0 a0VarE = a0.e();
                String str = g.l;
                a0VarE.a(str, "Processing command " + g.this.h + ", " + intExtra);
                PowerManager.WakeLock wakeLockB = x4.a0.b(g.this.a, action + " (" + intExtra + ")");
                try {
                    a0.e().a(str, "Acquiring operation wake lock (" + action + ") " + wakeLockB);
                    wakeLockB.acquire();
                    g gVar2 = g.this;
                    gVar2.f.o(gVar2.h, intExtra, gVar2);
                    a0.e().a(str, "Releasing operation wake lock (" + action + ") " + wakeLockB);
                    wakeLockB.release();
                    executorC = g.this.b.c();
                    dVar = new d(g.this);
                } catch (Throwable th2) {
                    try {
                        a0 a0VarE2 = a0.e();
                        String str2 = g.l;
                        a0VarE2.d(str2, "Unexpected error in onHandleIntent", th2);
                        a0.e().a(str2, "Releasing operation wake lock (" + action + ") " + wakeLockB);
                        wakeLockB.release();
                        executorC = g.this.b.c();
                        dVar = new d(g.this);
                    } catch (Throwable th3) {
                        a0.e().a(g.l, "Releasing operation wake lock (" + action + ") " + wakeLockB);
                        wakeLockB.release();
                        g.this.b.c().execute(new d(g.this));
                        throw th3;
                    }
                }
                executorC.execute(dVar);
            }
        }
    }

    static class b implements Runnable {
        private final g a;
        private final Intent b;
        private final int c;

        b(g gVar, Intent intent, int i) {
            this.a = gVar;
            this.b = intent;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(this.b, this.c);
        }
    }

    interface c {
        void b();
    }

    static class d implements Runnable {
        private final g a;

        d(g gVar) {
            this.a = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.d();
        }
    }

    g(Context context) {
        this(context, null, null, null);
    }

    private void c() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    private boolean j(String str) {
        c();
        synchronized (this.g) {
            try {
                Iterator<Intent> it = this.g.iterator();
                while (it.hasNext()) {
                    if (str.equals(it.next().getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void l() {
        c();
        PowerManager.WakeLock wakeLockB = x4.a0.b(this.a, "ProcessCommand");
        try {
            wakeLockB.acquire();
            this.e.A().b(new a());
        } finally {
            wakeLockB.release();
        }
    }

    public boolean a(Intent intent, int i) {
        a0 a0VarE = a0.e();
        String str = l;
        a0VarE.a(str, "Adding command " + intent + " (" + i + ")");
        c();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            a0.e().k(str, "Unknown command. Ignoring");
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && j("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", i);
        synchronized (this.g) {
            try {
                boolean zIsEmpty = this.g.isEmpty();
                this.g.add(intent);
                if (zIsEmpty) {
                    l();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    @Override // zm0.f
    public void b(WorkGenerationalId workGenerationalId, boolean z) {
        this.b.c().execute(new b(this, androidx.p000work.impl.background.systemalarm.b.d(this.a, workGenerationalId, z), 0));
    }

    void d() {
        a0 a0VarE = a0.e();
        String str = l;
        a0VarE.a(str, "Checking if commands are complete.");
        c();
        synchronized (this.g) {
            try {
                if (this.h != null) {
                    a0.e().a(str, "Removing command " + this.h);
                    if (!this.g.remove(0).equals(this.h)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.h = null;
                }
                wa.a aVarD = this.b.d();
                if (!this.f.n() && this.g.isEmpty() && !aVarD.c0()) {
                    a0.e().a(str, "No more commands & intents.");
                    c cVar = this.i;
                    if (cVar != null) {
                        cVar.b();
                    }
                } else if (!this.g.isEmpty()) {
                    l();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    t e() {
        return this.d;
    }

    wa.b f() {
        return this.b;
    }

    o0 g() {
        return this.e;
    }

    h0 h() {
        return this.c;
    }

    k0 i() {
        return this.k;
    }

    void k() {
        a0.e().a(l, "Destroying SystemAlarmDispatcher");
        this.d.m(this);
        this.i = null;
    }

    void m(c cVar) {
        if (this.i != null) {
            a0.e().c(l, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            this.i = cVar;
        }
    }

    g(Context context, t tVar, o0 o0Var, k0 k0Var) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.j = z.create();
        o0Var = o0Var == null ? o0.u(context) : o0Var;
        this.e = o0Var;
        this.f = new androidx.p000work.impl.background.systemalarm.b(applicationContext, o0Var.s().getClock(), this.j);
        this.c = new h0(o0Var.s().getRunnableScheduler());
        tVar = tVar == null ? o0Var.w() : tVar;
        this.d = tVar;
        wa.b bVarA = o0Var.A();
        this.b = bVarA;
        this.k = k0Var == null ? new m0(tVar, bVarA) : k0Var;
        tVar.e(this);
        this.g = new ArrayList();
        this.h = null;
    }
}
