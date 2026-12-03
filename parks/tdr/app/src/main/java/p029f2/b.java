package p029f2;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.a;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p019d2.l;
import p019d2.u;
import p024e2.e;
import p024e2.i;
import p039h2.c;
import p039h2.d;
import p059l2.p;
import p064m2.g;

/* JADX INFO: compiled from: GreedyScheduler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b implements e, c, p024e2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f17314i = l.f("GreedyScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f17315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f17316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f17317c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f17319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f17320f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Boolean f17322h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<p> f17318d = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f17321g = new Object();

    public b(Context context, a aVar, p068n2.a aVar2, i iVar) {
        this.f17315a = context;
        this.f17316b = iVar;
        this.f17317c = new d(context, aVar2, this);
        this.f17319e = new a(this, aVar.k());
    }

    private void g() {
        this.f17322h = Boolean.valueOf(g.b(this.f17315a, this.f17316b.n()));
    }

    private void h() {
        if (this.f17320f) {
            return;
        }
        this.f17316b.r().c(this);
        this.f17320f = true;
    }

    private void i(String str) {
        synchronized (this.f17321g) {
            try {
                for (p pVar : this.f17318d) {
                    if (pVar.f18075a.equals(str)) {
                        l.c().a(f17314i, String.format("Stopping tracking for %s", str), new Throwable[0]);
                        this.f17318d.remove(pVar);
                        this.f17317c.d(this.f17318d);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p024e2.e
    public void a(String str) {
        if (this.f17322h == null) {
            g();
        }
        if (!this.f17322h.booleanValue()) {
            l.c().d(f17314i, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        h();
        l.c().a(f17314i, String.format("Cancelling work ID %s", str), new Throwable[0]);
        a aVar = this.f17319e;
        if (aVar != null) {
            aVar.b(str);
        }
        this.f17316b.C(str);
    }

    @Override // p039h2.c
    public void b(List<String> list) {
        for (String str : list) {
            l.c().a(f17314i, String.format("Constraints not met: Cancelling work ID %s", str), new Throwable[0]);
            this.f17316b.C(str);
        }
    }

    @Override // p024e2.e
    public void c(p... pVarArr) {
        if (this.f17322h == null) {
            g();
        }
        if (!this.f17322h.booleanValue()) {
            l.c().d(f17314i, "Ignoring schedule request in a secondary process", new Throwable[0]);
            return;
        }
        h();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (p pVar : pVarArr) {
            long jA = pVar.a();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (pVar.f18076b == u.a.ENQUEUED) {
                if (jCurrentTimeMillis < jA) {
                    a aVar = this.f17319e;
                    if (aVar != null) {
                        aVar.a(pVar);
                    }
                } else if (!pVar.b()) {
                    l.c().a(f17314i, String.format("Starting work for %s", pVar.f18075a), new Throwable[0]);
                    this.f17316b.z(pVar.f18075a);
                } else if (pVar.f18084j.h()) {
                    l.c().a(f17314i, String.format("Ignoring WorkSpec %s, Requires device idle.", pVar), new Throwable[0]);
                } else if (pVar.f18084j.e()) {
                    l.c().a(f17314i, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", pVar), new Throwable[0]);
                } else {
                    hashSet.add(pVar);
                    hashSet2.add(pVar.f18075a);
                }
            }
        }
        synchronized (this.f17321g) {
            try {
                if (!hashSet.isEmpty()) {
                    l.c().a(f17314i, String.format("Starting tracking for [%s]", TextUtils.join(",", hashSet2)), new Throwable[0]);
                    this.f17318d.addAll(hashSet);
                    this.f17317c.d(this.f17318d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p024e2.e
    public boolean d() {
        return false;
    }

    @Override // p024e2.b
    public void e(String str, boolean z4) {
        i(str);
    }

    @Override // p039h2.c
    public void f(List<String> list) {
        for (String str : list) {
            l.c().a(f17314i, String.format("Constraints met: Scheduling work ID %s", str), new Throwable[0]);
            this.f17316b.z(str);
        }
    }
}
