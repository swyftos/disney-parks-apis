package oa;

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
import p003qa.f;
import p003qa.h;
import p003qa.i;
import sa.n;
import ua.WorkGenerationalId;
import ua.u;
import x4.w;
import zm0.k0;
import zm0.t;
import zm0.v;
import zm0.y;
import zm0.z;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class b implements v, f, zm0.f {
    private static final String o = a0.i("GreedyScheduler");
    private final Context a;
    private oa.a c;
    private boolean d;
    private final t g;
    private final k0 h;
    private final androidx.p000work.c i;
    Boolean k;
    private final h l;
    private final wa.b m;
    private final d n;
    private final Map<WorkGenerationalId, f2> b = new HashMap();
    private final Object e = new Object();
    private final z f = z.create();
    private final Map<WorkGenerationalId, C0277b> j = new HashMap();

    /* JADX INFO: renamed from: oa.b$b, reason: collision with other inner class name */
    private static class C0277b {
        final int a;
        final long b;

        private C0277b(int i, long j) {
            this.a = i;
            this.b = j;
        }
    }

    public b(Context context, androidx.p000work.c cVar, n nVar, t tVar, k0 k0Var, wa.b bVar) {
        this.a = context;
        n0 runnableScheduler = cVar.getRunnableScheduler();
        this.c = new oa.a(this, runnableScheduler, cVar.getClock());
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
                WorkGenerationalId workGenerationalIdA = ua.z.a(uVar);
                C0277b c0277b = this.j.get(workGenerationalIdA);
                if (c0277b == null) {
                    c0277b = new C0277b(uVar.runAttemptCount, this.i.getClock().currentTimeMillis());
                    this.j.put(workGenerationalIdA, c0277b);
                }
                jMax = c0277b.b + (((long) Math.max((uVar.runAttemptCount - c0277b.a) - 5, 0)) * 30000);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jMax;
    }

    @Override // zm0.v
    public boolean a() {
        return false;
    }

    @Override // zm0.f
    public void b(WorkGenerationalId workGenerationalId, boolean z) {
        y yVarA = this.f.a(workGenerationalId);
        if (yVarA != null) {
            this.n.b(yVarA);
        }
        h(workGenerationalId);
        if (z) {
            return;
        }
        synchronized (this.e) {
            this.j.remove(workGenerationalId);
        }
    }

    @Override // p003qa.f
    public void c(u uVar, p003qa.b bVar) {
        WorkGenerationalId workGenerationalIdA = ua.z.a(uVar);
        if (bVar instanceof qa.b.a) {
            if (this.f.e(workGenerationalIdA)) {
                return;
            }
            a0.e().a(o, "Constraints met: Scheduling work ID " + workGenerationalIdA);
            y yVarB = this.f.b(workGenerationalIdA);
            this.n.c(yVarB);
            this.h.d(yVarB);
            return;
        }
        a0.e().a(o, "Constraints not met: Cancelling work ID " + workGenerationalIdA);
        y yVarA = this.f.a(workGenerationalIdA);
        if (yVarA != null) {
            this.n.b(yVarA);
            this.h.c(yVarA, ((p003qa.b.ConstraintsNotMet) bVar).getReason());
        }
    }

    @Override // zm0.v
    public void d(String str) {
        if (this.k == null) {
            f();
        }
        if (!this.k.booleanValue()) {
            a0.e().f(o, "Ignoring schedule request in non-main process");
            return;
        }
        g();
        a0.e().a(o, "Cancelling work ID " + str);
        oa.a aVar = this.c;
        if (aVar != null) {
            aVar.b(str);
        }
        for (y yVar : this.f.remove(str)) {
            this.n.b(yVar);
            this.h.b(yVar);
        }
    }

    @Override // zm0.v
    public void e(u... uVarArr) {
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
            if (!this.f.e(ua.z.a(uVar))) {
                long jMax = Math.max(uVar.c(), i(uVar));
                long jCurrentTimeMillis = this.i.getClock().currentTimeMillis();
                if (uVar.com.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String == s0.c.ENQUEUED) {
                    if (jCurrentTimeMillis < jMax) {
                        oa.a aVar = this.c;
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
                    } else if (!this.f.e(ua.z.a(uVar))) {
                        a0.e().a(o, "Starting work for " + uVar.id);
                        y yVarC = this.f.c(uVar);
                        this.n.c(yVarC);
                        this.h.d(yVarC);
                    }
                }
            }
        }
        synchronized (this.e) {
            try {
                if (!hashSet.isEmpty()) {
                    a0.e().a(o, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    for (u uVar2 : hashSet) {
                        WorkGenerationalId workGenerationalIdA = ua.z.a(uVar2);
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
}
