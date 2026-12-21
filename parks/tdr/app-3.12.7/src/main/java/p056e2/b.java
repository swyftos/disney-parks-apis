package p056e2;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.a;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p030c2.l;
import p030c2.u;
import p043d2.e;
import p043d2.i;
import p082g2.c;
import p082g2.d;
import p134k2.p;
import p148l2.g;

/* JADX INFO: compiled from: GreedyScheduler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b implements e, c, p043d2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f32992i = l.f("GreedyScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f32993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f32994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f32995c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f32997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f32998f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Boolean f33000h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<p> f32996d = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f32999g = new Object();

    public b(Context context, a aVar, p161m2.a aVar2, i iVar) {
        this.f32993a = context;
        this.f32994b = iVar;
        this.f32995c = new d(context, aVar2, this);
        this.f32997e = new a(this, aVar.k());
    }

    private void g() {
        this.f33000h = Boolean.valueOf(g.b(this.f32993a, this.f32994b.n()));
    }

    private void h() {
        if (this.f32998f) {
            return;
        }
        this.f32994b.r().c(this);
        this.f32998f = true;
    }

    private void i(String str) {
        synchronized (this.f32999g) {
            try {
                for (p pVar : this.f32996d) {
                    if (pVar.f47037a.equals(str)) {
                        l.c().a(f32992i, String.format("Stopping tracking for %s", str), new Throwable[0]);
                        this.f32996d.remove(pVar);
                        this.f32995c.d(this.f32996d);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p043d2.e
    public void a(p... pVarArr) {
        if (this.f33000h == null) {
            g();
        }
        if (!this.f33000h.booleanValue()) {
            l.c().d(f32992i, "Ignoring schedule request in a secondary process", new Throwable[0]);
            return;
        }
        h();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (p pVar : pVarArr) {
            long jA = pVar.a();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (pVar.f47038b == u.a.ENQUEUED) {
                if (jCurrentTimeMillis < jA) {
                    a aVar = this.f32997e;
                    if (aVar != null) {
                        aVar.a(pVar);
                    }
                } else if (!pVar.b()) {
                    l.c().a(f32992i, String.format("Starting work for %s", pVar.f47037a), new Throwable[0]);
                    this.f32994b.z(pVar.f47037a);
                } else if (pVar.f47046j.h()) {
                    l.c().a(f32992i, String.format("Ignoring WorkSpec %s, Requires device idle.", pVar), new Throwable[0]);
                } else if (pVar.f47046j.e()) {
                    l.c().a(f32992i, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", pVar), new Throwable[0]);
                } else {
                    hashSet.add(pVar);
                    hashSet2.add(pVar.f47037a);
                }
            }
        }
        synchronized (this.f32999g) {
            try {
                if (!hashSet.isEmpty()) {
                    l.c().a(f32992i, String.format("Starting tracking for [%s]", TextUtils.join(",", hashSet2)), new Throwable[0]);
                    this.f32996d.addAll(hashSet);
                    this.f32995c.d(this.f32996d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p082g2.c
    public void b(List<String> list) {
        for (String str : list) {
            l.c().a(f32992i, String.format("Constraints not met: Cancelling work ID %s", str), new Throwable[0]);
            this.f32994b.C(str);
        }
    }

    @Override // p043d2.e
    public void c(String str) {
        if (this.f33000h == null) {
            g();
        }
        if (!this.f33000h.booleanValue()) {
            l.c().d(f32992i, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        h();
        l.c().a(f32992i, String.format("Cancelling work ID %s", str), new Throwable[0]);
        a aVar = this.f32997e;
        if (aVar != null) {
            aVar.b(str);
        }
        this.f32994b.C(str);
    }

    @Override // p043d2.e
    public boolean d() {
        return false;
    }

    @Override // p043d2.b
    public void e(String str, boolean z10) {
        i(str);
    }

    @Override // p082g2.c
    public void f(List<String> list) {
        for (String str : list) {
            l.c().a(f32992i, String.format("Constraints met: Scheduling work ID %s", str), new Throwable[0]);
            this.f32994b.z(str);
        }
    }
}
