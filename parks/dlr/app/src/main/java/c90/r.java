package c90;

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

/* JADX INFO: loaded from: classes28.dex */
public class r {
    private final Context a;
    private final w80.e b;
    private final d90.d c;
    private final x d;
    private final Executor e;
    private final e90.b f;
    private final f90.a g;
    private final f90.a h;
    private final d90.c i;

    @Inject
    public r(Context context, w80.e eVar, d90.d dVar, x xVar, Executor executor, e90.b bVar, f90.a aVar, f90.a aVar2, d90.c cVar) {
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

    public static /* synthetic */ Object b(r rVar, Iterable iterable, v80.o oVar, long j) {
        rVar.c.u1(iterable);
        rVar.c.S(oVar, rVar.g.getTime() + j);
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

    public static /* synthetic */ Object f(r rVar, v80.o oVar, int i) {
        rVar.d.a(oVar, i + 1);
        return null;
    }

    public static /* synthetic */ Object g(r rVar, v80.o oVar, long j) {
        rVar.c.S(oVar, rVar.g.getTime() + j);
        return null;
    }

    public static /* synthetic */ Object h(r rVar, Map map) {
        rVar.getClass();
        for (Map.Entry entry : map.entrySet()) {
            rVar.i.c(((Integer) entry.getValue()).intValue(), y80.c.b.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    public static /* synthetic */ void i(final r rVar, final v80.o oVar, final int i, Runnable runnable) {
        rVar.getClass();
        try {
            e90.b bVar = rVar.f;
            final d90.d dVar = rVar.c;
            Objects.requireNonNull(dVar);
            bVar.a(new e90.b.a() { // from class: c90.i
                @Override // e90.b.a
                public final Object execute() {
                    return Integer.valueOf(dVar.r());
                }
            });
            if (rVar.k()) {
                rVar.l(oVar, i);
            } else {
                rVar.f.a(new e90.b.a() { // from class: c90.j
                    @Override // e90.b.a
                    public final Object execute() {
                        return r.f(this.a, oVar, i);
                    }
                });
            }
        } catch (e90.a unused) {
            rVar.d.a(oVar, i + 1);
        } finally {
            runnable.run();
        }
    }

    public v80.i j(w80.m mVar) {
        e90.b bVar = this.f;
        final d90.c cVar = this.i;
        Objects.requireNonNull(cVar);
        return mVar.a(v80.i.a().i(this.g.getTime()).k(this.h.getTime()).j("GDT_CLIENT_METRICS").h(new v80.h(t80.c.b("proto"), ((y80.a) bVar.a(new e90.b.a() { // from class: c90.h
            @Override // e90.b.a
            public final Object execute() {
                return cVar.n();
            }
        })).f())).d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public w80.g l(final v80.o oVar, int i) {
        w80.g gVarB;
        w80.m mVar = this.b.get(oVar.b());
        w80.g gVarE = w80.g.e(0L);
        final long j = 0;
        while (((Boolean) this.f.a(new e90.b.a() { // from class: c90.k
            @Override // e90.b.a
            public final Object execute() {
                return Boolean.valueOf(this.a.c.U(oVar));
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f.a(new e90.b.a() { // from class: c90.l
                @Override // e90.b.a
                public final Object execute() {
                    return this.a.c.f1(oVar);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return gVarE;
            }
            if (mVar == null) {
                z80.a.a("Uploader", "Unknown backend for %s, deleting event batch for it...", oVar);
                gVarB = w80.g.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((d90.k) it.next()).b());
                }
                if (oVar.e()) {
                    arrayList.add(this.j(mVar));
                }
                gVarB = mVar.b(w80.f.a().b(arrayList).c(oVar.c()).a());
            }
            gVarE = gVarB;
            if (gVarE.c() == w80.g.a.TRANSIENT_ERROR) {
                final r rVar = this;
                final v80.o oVar2 = oVar;
                this.f.a(new e90.b.a() { // from class: c90.m
                    @Override // e90.b.a
                    public final Object execute() {
                        return r.b(this.a, iterable, oVar2, j);
                    }
                });
                rVar.d.b(oVar2, i + 1, true);
                return gVarE;
            }
            final r rVar2 = this;
            v80.o oVar3 = oVar;
            rVar2.f.a(new e90.b.a() { // from class: c90.n
                @Override // e90.b.a
                public final Object execute() {
                    return r.e(this.a, iterable);
                }
            });
            if (gVarE.c() == w80.g.a.OK) {
                long jMax = Math.max(j, gVarE.b());
                if (oVar3.e()) {
                    rVar2.f.a(new e90.b.a() { // from class: c90.o
                        @Override // e90.b.a
                        public final Object execute() {
                            return r.c(this.a);
                        }
                    });
                }
                j = jMax;
            } else if (gVarE.c() == w80.g.a.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strJ = ((d90.k) it2.next()).b().j();
                    if (map.containsKey(strJ)) {
                        map.put(strJ, Integer.valueOf(((Integer) map.get(strJ)).intValue() + 1));
                    } else {
                        map.put(strJ, 1);
                    }
                }
                rVar2.f.a(new e90.b.a() { // from class: c90.p
                    @Override // e90.b.a
                    public final Object execute() {
                        return r.h(this.a, map);
                    }
                });
            }
            this = rVar2;
            oVar = oVar3;
        }
        final r rVar3 = this;
        final v80.o oVar4 = oVar;
        rVar3.f.a(new e90.b.a() { // from class: c90.q
            @Override // e90.b.a
            public final Object execute() {
                return r.g(this.a, oVar4, j);
            }
        });
        return gVarE;
    }

    public void m(final v80.o oVar, final int i, final Runnable runnable) {
        this.e.execute(new Runnable() { // from class: c90.g
            @Override // java.lang.Runnable
            public final void run() {
                r.i(this.a, oVar, i, runnable);
            }
        });
    }
}
