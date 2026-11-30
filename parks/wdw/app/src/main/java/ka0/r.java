package ka0;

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

/* JADX INFO: loaded from: classes30.dex */
public class r {
    private final Context a;
    private final ea0.e b;
    private final la0.d c;
    private final x d;
    private final Executor e;
    private final ma0.b f;
    private final na0.a g;
    private final na0.a h;
    private final la0.c i;

    @Inject
    public r(Context context, ea0.e eVar, la0.d dVar, x xVar, Executor executor, ma0.b bVar, na0.a aVar, na0.a aVar2, la0.c cVar) {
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

    public static /* synthetic */ Object b(r rVar, Iterable iterable, da0.o oVar, long j) {
        rVar.c.p1(iterable);
        rVar.c.R(oVar, rVar.g.getTime() + j);
        return null;
    }

    public static /* synthetic */ Object c(r rVar) {
        rVar.i.b();
        return null;
    }

    public static /* synthetic */ Object e(r rVar, Iterable iterable) {
        rVar.c.D0(iterable);
        return null;
    }

    public static /* synthetic */ Object f(r rVar, da0.o oVar, int i) {
        rVar.d.b(oVar, i + 1);
        return null;
    }

    public static /* synthetic */ Object g(r rVar, da0.o oVar, long j) {
        rVar.c.R(oVar, rVar.g.getTime() + j);
        return null;
    }

    public static /* synthetic */ Object h(r rVar, Map map) {
        rVar.getClass();
        for (Map.Entry entry : map.entrySet()) {
            rVar.i.c(((Integer) entry.getValue()).intValue(), ga0.c.b.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    public static /* synthetic */ void i(final r rVar, final da0.o oVar, final int i, Runnable runnable) {
        rVar.getClass();
        try {
            ma0.b bVar = rVar.f;
            final la0.d dVar = rVar.c;
            Objects.requireNonNull(dVar);
            bVar.a(new ma0.b.a() { // from class: ka0.i
                @Override // ma0.b.a
                public final Object execute() {
                    return Integer.valueOf(dVar.r());
                }
            });
            if (rVar.k()) {
                rVar.l(oVar, i);
            } else {
                rVar.f.a(new ma0.b.a() { // from class: ka0.j
                    @Override // ma0.b.a
                    public final Object execute() {
                        return r.f(this.a, oVar, i);
                    }
                });
            }
        } catch (ma0.a unused) {
            rVar.d.b(oVar, i + 1);
        } finally {
            runnable.run();
        }
    }

    public da0.i j(ea0.m mVar) {
        ma0.b bVar = this.f;
        final la0.c cVar = this.i;
        Objects.requireNonNull(cVar);
        return mVar.a(da0.i.a().i(this.g.getTime()).k(this.h.getTime()).j("GDT_CLIENT_METRICS").h(new da0.h(ba0.c.b("proto"), ((ga0.a) bVar.a(new ma0.b.a() { // from class: ka0.h
            @Override // ma0.b.a
            public final Object execute() {
                return cVar.n();
            }
        })).f())).d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public ea0.g l(final da0.o oVar, int i) {
        ea0.g gVarB;
        ea0.m mVar = this.b.get(oVar.b());
        ea0.g gVarE = ea0.g.e(0L);
        final long j = 0;
        while (((Boolean) this.f.a(new ma0.b.a() { // from class: ka0.k
            @Override // ma0.b.a
            public final Object execute() {
                return Boolean.valueOf(this.a.c.s(oVar));
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f.a(new ma0.b.a() { // from class: ka0.l
                @Override // ma0.b.a
                public final Object execute() {
                    return this.a.c.A(oVar);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return gVarE;
            }
            if (mVar == null) {
                ha0.a.a("Uploader", "Unknown backend for %s, deleting event batch for it...", oVar);
                gVarB = ea0.g.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((la0.k) it.next()).b());
                }
                if (oVar.e()) {
                    arrayList.add(this.j(mVar));
                }
                gVarB = mVar.b(ea0.f.a().b(arrayList).c(oVar.c()).a());
            }
            gVarE = gVarB;
            if (gVarE.c() == ea0.g.a.TRANSIENT_ERROR) {
                final r rVar = this;
                final da0.o oVar2 = oVar;
                this.f.a(new ma0.b.a() { // from class: ka0.m
                    @Override // ma0.b.a
                    public final Object execute() {
                        return r.b(this.a, iterable, oVar2, j);
                    }
                });
                rVar.d.a(oVar2, i + 1, true);
                return gVarE;
            }
            final r rVar2 = this;
            da0.o oVar3 = oVar;
            rVar2.f.a(new ma0.b.a() { // from class: ka0.n
                @Override // ma0.b.a
                public final Object execute() {
                    return r.e(this.a, iterable);
                }
            });
            if (gVarE.c() == ea0.g.a.OK) {
                long jMax = Math.max(j, gVarE.b());
                if (oVar3.e()) {
                    rVar2.f.a(new ma0.b.a() { // from class: ka0.o
                        @Override // ma0.b.a
                        public final Object execute() {
                            return r.c(this.a);
                        }
                    });
                }
                j = jMax;
            } else if (gVarE.c() == ea0.g.a.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strJ = ((la0.k) it2.next()).b().j();
                    if (map.containsKey(strJ)) {
                        map.put(strJ, Integer.valueOf(((Integer) map.get(strJ)).intValue() + 1));
                    } else {
                        map.put(strJ, 1);
                    }
                }
                rVar2.f.a(new ma0.b.a() { // from class: ka0.p
                    @Override // ma0.b.a
                    public final Object execute() {
                        return r.h(this.a, map);
                    }
                });
            }
            this = rVar2;
            oVar = oVar3;
        }
        final r rVar3 = this;
        final da0.o oVar4 = oVar;
        rVar3.f.a(new ma0.b.a() { // from class: ka0.q
            @Override // ma0.b.a
            public final Object execute() {
                return r.g(this.a, oVar4, j);
            }
        });
        return gVarE;
    }

    public void m(final da0.o oVar, final int i, final Runnable runnable) {
        this.e.execute(new Runnable() { // from class: ka0.g
            @Override // java.lang.Runnable
            public final void run() {
                r.i(this.a, oVar, i, runnable);
            }
        });
    }
}
