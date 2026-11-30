package t90;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class r {
    private final Context a;
    private final n90.e b;
    private final u90.d c;
    private final x d;
    private final Executor e;
    private final v90.b f;
    private final w90.a g;
    private final w90.a h;
    private final u90.c i;

    @Inject
    public r(Context context, n90.e eVar, u90.d dVar, x xVar, Executor executor, v90.b bVar, w90.a aVar, w90.a aVar2, u90.c cVar) {
        this.a = context;
        this.b = eVar;
        this.c = dVar;
        this.d = xVar;
        this.e = executor;
        this.f = bVar;
        this.g = aVar;
        this.h = aVar2;
        this.i = cVar;
    }

    public static /* synthetic */ Object b(r rVar, Iterable iterable, m90.o oVar, long j) {
        rVar.c.s1(iterable);
        rVar.c.u(oVar, rVar.g.a() + j);
        return null;
    }

    public static /* synthetic */ Object c(r rVar) {
        rVar.i.b();
        return null;
    }

    public static /* synthetic */ Object e(r rVar, Iterable iterable) {
        rVar.c.E0(iterable);
        return null;
    }

    public static /* synthetic */ Object f(r rVar, m90.o oVar, int i) {
        rVar.d.a(oVar, i + 1);
        return null;
    }

    public static /* synthetic */ Object g(r rVar, m90.o oVar, long j) {
        rVar.c.u(oVar, rVar.g.a() + j);
        return null;
    }

    public static /* synthetic */ Object h(r rVar, Map map) {
        rVar.getClass();
        for (Map.Entry entry : map.entrySet()) {
            rVar.i.f(((Integer) entry.getValue()).intValue(), p90.c.b.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    public static /* synthetic */ void i(final r rVar, final m90.o oVar, final int i, Runnable runnable) {
        rVar.getClass();
        try {
            v90.b bVar = rVar.f;
            final u90.d dVar = rVar.c;
            Objects.requireNonNull(dVar);
            bVar.a(new v90.b.a() { // from class: t90.i
                @Override // v90.b.a
                public final Object execute() {
                    return Integer.valueOf(dVar.j());
                }
            });
            if (rVar.k()) {
                rVar.l(oVar, i);
            } else {
                rVar.f.a(new v90.b.a() { // from class: t90.j
                    @Override // v90.b.a
                    public final Object execute() {
                        return r.f(this.a, oVar, i);
                    }
                });
            }
        } catch (v90.a unused) {
            rVar.d.a(oVar, i + 1);
        } finally {
            runnable.run();
        }
    }

    public m90.i j(n90.m mVar) {
        v90.b bVar = this.f;
        final u90.c cVar = this.i;
        Objects.requireNonNull(cVar);
        return mVar.a(m90.i.a().i(this.g.a()).k(this.h.a()).j("GDT_CLIENT_METRICS").h(new m90.h(k90.c.b("proto"), ((p90.a) bVar.a(new v90.b.a() { // from class: t90.h
            @Override // v90.b.a
            public final Object execute() {
                return cVar.i();
            }
        })).f())).d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public n90.g l(final m90.o oVar, int i) {
        n90.g gVarB;
        n90.m mVar = this.b.get(oVar.b());
        n90.g gVarE = n90.g.e(0L);
        final long j = 0;
        while (((Boolean) this.f.a(new v90.b.a() { // from class: t90.k
            @Override // v90.b.a
            public final Object execute() {
                return Boolean.valueOf(this.a.c.I(oVar));
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f.a(new v90.b.a() { // from class: t90.l
                @Override // v90.b.a
                public final Object execute() {
                    return this.a.c.R(oVar);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return gVarE;
            }
            if (mVar == null) {
                q90.a.a("Uploader", "Unknown backend for %s, deleting event batch for it...", oVar);
                gVarB = n90.g.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((u90.k) it.next()).b());
                }
                if (oVar.e()) {
                    arrayList.add(this.j(mVar));
                }
                gVarB = mVar.b(n90.f.a().b(arrayList).c(oVar.c()).a());
            }
            gVarE = gVarB;
            if (gVarE.c() == n90.g.a.TRANSIENT_ERROR) {
                final r rVar = this;
                final m90.o oVar2 = oVar;
                this.f.a(new v90.b.a() { // from class: t90.m
                    @Override // v90.b.a
                    public final Object execute() {
                        return r.b(this.a, iterable, oVar2, j);
                    }
                });
                rVar.d.b(oVar2, i + 1, true);
                return gVarE;
            }
            final r rVar2 = this;
            m90.o oVar3 = oVar;
            rVar2.f.a(new v90.b.a() { // from class: t90.n
                @Override // v90.b.a
                public final Object execute() {
                    return r.e(this.a, iterable);
                }
            });
            if (gVarE.c() == n90.g.a.OK) {
                long jMax = Math.max(j, gVarE.b());
                if (oVar3.e()) {
                    rVar2.f.a(new v90.b.a() { // from class: t90.o
                        @Override // v90.b.a
                        public final Object execute() {
                            return r.c(this.a);
                        }
                    });
                }
                j = jMax;
            } else if (gVarE.c() == n90.g.a.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strJ = ((u90.k) it2.next()).b().j();
                    if (map.containsKey(strJ)) {
                        map.put(strJ, Integer.valueOf(((Integer) map.get(strJ)).intValue() + 1));
                    } else {
                        map.put(strJ, 1);
                    }
                }
                rVar2.f.a(new v90.b.a() { // from class: t90.p
                    @Override // v90.b.a
                    public final Object execute() {
                        return r.h(this.a, map);
                    }
                });
            }
            this = rVar2;
            oVar = oVar3;
        }
        final r rVar3 = this;
        final m90.o oVar4 = oVar;
        rVar3.f.a(new v90.b.a() { // from class: t90.q
            @Override // v90.b.a
            public final Object execute() {
                return r.g(this.a, oVar4, j);
            }
        });
        return gVarE;
    }

    public void m(final m90.o oVar, final int i, final Runnable runnable) {
        this.e.execute(new Runnable() { // from class: t90.g
            @Override // java.lang.Runnable
            public final void run() {
                r.i(this.a, oVar, i, runnable);
            }
        });
    }
}
