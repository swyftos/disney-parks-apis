package ha;

import android.content.Context;
import android.text.TextUtils;
import androidx.p000work.a0;
import androidx.p000work.e;
import androidx.p000work.n0;
import androidx.p000work.s0;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.f2;
import la.n;
import ln0.k0;
import ln0.t;
import ln0.v;
import ln0.y;
import ln0.z;
import na.WorkGenerationalId;
import na.u;
import p002ja.f;
import p002ja.h;
import p002ja.i;
import t4.w;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b implements v, f, ln0.f {
    private static final String o = a0.i("GreedyScheduler");
    private final Context a;
    private ha.a c;
    private boolean d;
    private final t g;
    private final k0 h;
    private final androidx.p000work.c i;
    Boolean k;
    private final h l;
    private final pa.b m;
    private final d n;
    private final Map<WorkGenerationalId, f2> b = new HashMap();
    private final Object e = new Object();
    private final z f = z.create();
    private final Map<WorkGenerationalId, C0185b> j = new HashMap();

    /* JADX INFO: renamed from: ha.b$b, reason: collision with other inner class name */
    private static class C0185b {
        final int a;
        final long b;

        private C0185b(int i, long j) {
            this.a = i;
            this.b = j;
        }
    }

    public b(Context context, androidx.p000work.c cVar, n nVar, t tVar, k0 k0Var, pa.b bVar) {
        this.a = context;
        n0 runnableScheduler = cVar.getRunnableScheduler();
        this.c = new ha.a(this, runnableScheduler, cVar.getClock());
        this.n = new d(runnableScheduler, k0Var);
        this.m = bVar;
        this.l = new h(nVar);
        this.i = cVar;
        this.g = tVar;
        this.h = k0Var;
    }

    private void f() {
        this.k = Boolean.valueOf(w.b(this.a, this.i));
    }

    private void g() {
        if (this.d) {
            return;
        }
        this.g.e(this);
        this.d = true;
    }

    private void h(WorkGenerationalId workGenerationalId) {
        f2 f2VarRemove;
        synchronized (this.e) {
            f2VarRemove = this.b.remove(workGenerationalId);
        }
        if (f2VarRemove != null) {
            a0.e().a(o, "Stopping tracking for " + workGenerationalId);
            f2VarRemove.cancel((CancellationException) null);
        }
    }

    private long i(u uVar) {
        long jMax;
        synchronized (this.e) {
            try {
                WorkGenerationalId workGenerationalIdA = na.z.a(uVar);
                C0185b c0185b = this.j.get(workGenerationalIdA);
                if (c0185b == null) {
                    c0185b = new C0185b(uVar.runAttemptCount, this.i.getClock().currentTimeMillis());
                    this.j.put(workGenerationalIdA, c0185b);
                }
                jMax = c0185b.b + (((long) Math.max((uVar.runAttemptCount - c0185b.a) - 5, 0)) * 30000);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jMax;
    }

    @Override // ln0.v
    public boolean a() {
        return false;
    }

    @Override // ln0.v
    public void b(u... uVarArr) {
        if (this.k == null) {
            f();
        }
        if (!this.k.booleanValue()) {
            a0.e().f(o, "Ignoring schedule request in a secondary process");
            return;
        }
        g();
        HashSet<u> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (u uVar : uVarArr) {
            if (!this.f.a(na.z.a(uVar))) {
                long jMax = Math.max(uVar.c(), i(uVar));
                long jCurrentTimeMillis = this.i.getClock().currentTimeMillis();
                if (uVar.state == s0.c.ENQUEUED) {
                    if (jCurrentTimeMillis < jMax) {
                        ha.a aVar = this.c;
                        if (aVar != null) {
                            aVar.a(uVar, jMax);
                        }
                    } else if (uVar.l()) {
                        e eVar = uVar.constraints;
                        if (eVar.getRequiresDeviceIdle()) {
                            a0.e().a(o, "Ignoring " + uVar + ". Requires device idle.");
                        } else if (eVar.g()) {
                            a0.e().a(o, "Ignoring " + uVar + ". Requires ContentUri triggers.");
                        } else {
                            hashSet.add(uVar);
                            hashSet2.add(uVar.id);
                        }
                    } else if (!this.f.a(na.z.a(uVar))) {
                        a0.e().a(o, "Starting work for " + uVar.id);
                        y yVarC = this.f.c(uVar);
                        this.n.c(yVarC);
                        this.h.e(yVarC);
                    }
                }
            }
        }
        synchronized (this.e) {
            try {
                if (!hashSet.isEmpty()) {
                    a0.e().a(o, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    for (u uVar2 : hashSet) {
                        WorkGenerationalId workGenerationalIdA = na.z.a(uVar2);
                        if (!this.b.containsKey(workGenerationalIdA)) {
                            this.b.put(workGenerationalIdA, i.c(this.l, uVar2, this.m.a(), this));
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // ln0.v
    public void c(String str) {
        if (this.k == null) {
            f();
        }
        if (!this.k.booleanValue()) {
            a0.e().f(o, "Ignoring schedule request in non-main process");
            return;
        }
        g();
        a0.e().a(o, "Cancelling work ID " + str);
        ha.a aVar = this.c;
        if (aVar != null) {
            aVar.b(str);
        }
        for (y yVar : this.f.remove(str)) {
            this.n.b(yVar);
            this.h.d(yVar);
        }
    }

    @Override // ln0.f
    public void d(WorkGenerationalId workGenerationalId, boolean z) {
        y yVarD = this.f.d(workGenerationalId);
        if (yVarD != null) {
            this.n.b(yVarD);
        }
        h(workGenerationalId);
        if (z) {
            return;
        }
        synchronized (this.e) {
            this.j.remove(workGenerationalId);
        }
    }

    @Override // p002ja.f
    public void e(u uVar, p002ja.b bVar) {
        WorkGenerationalId workGenerationalIdA = na.z.a(uVar);
        if (bVar instanceof ja.b.a) {
            if (this.f.a(workGenerationalIdA)) {
                return;
            }
            a0.e().a(o, "Constraints met: Scheduling work ID " + workGenerationalIdA);
            y yVarE = this.f.e(workGenerationalIdA);
            this.n.c(yVarE);
            this.h.e(yVarE);
            return;
        }
        a0.e().a(o, "Constraints not met: Cancelling work ID " + workGenerationalIdA);
        y yVarD = this.f.d(workGenerationalIdA);
        if (yVarD != null) {
            this.n.b(yVarD);
            this.h.c(yVarD, ((p002ja.b.ConstraintsNotMet) bVar).getReason());
        }
    }
}
