package p4;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import q4.AbstractC1367k;
import q4.InterfaceC1359c;
import q4.InterfaceC1360d;

/* JADX INFO: compiled from: Uploader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j4.e f19363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC1360d f19364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x f19365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f19366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final r4.a f19367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final s4.a f19368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final s4.a f19369h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final InterfaceC1359c f19370i;

    @o7.a
    public r(Context context, j4.e eVar, InterfaceC1360d interfaceC1360d, x xVar, Executor executor, r4.a aVar, s4.a aVar2, s4.a aVar3, InterfaceC1359c interfaceC1359c) {
        this.f19362a = context;
        this.f19363b = eVar;
        this.f19364c = interfaceC1360d;
        this.f19365d = xVar;
        this.f19366e = executor;
        this.f19367f = aVar;
        this.f19368g = aVar2;
        this.f19369h = aVar3;
        this.f19370i = interfaceC1359c;
    }

    public static /* synthetic */ Object b(r rVar, Iterable iterable, i4.o oVar, long j5) {
        rVar.f19364c.c0(iterable);
        rVar.f19364c.I0(oVar, rVar.f19368g.a() + j5);
        return null;
    }

    public static /* synthetic */ Object c(r rVar) {
        rVar.f19370i.c();
        return null;
    }

    public static /* synthetic */ Object e(r rVar, Iterable iterable) {
        rVar.f19364c.n(iterable);
        return null;
    }

    public static /* synthetic */ Object f(r rVar, i4.o oVar, int i5) {
        rVar.f19365d.b(oVar, i5 + 1);
        return null;
    }

    public static /* synthetic */ Object g(r rVar, i4.o oVar, long j5) {
        rVar.f19364c.I0(oVar, rVar.f19368g.a() + j5);
        return null;
    }

    public static /* synthetic */ Object h(r rVar, Map map) {
        rVar.getClass();
        for (Map.Entry entry : map.entrySet()) {
            rVar.f19370i.h(((Integer) entry.getValue()).intValue(), l4.c.b.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    public static /* synthetic */ void i(final r rVar, final i4.o oVar, final int i5, Runnable runnable) {
        rVar.getClass();
        try {
            r4.a aVar = rVar.f19367f;
            final InterfaceC1360d interfaceC1360d = rVar.f19364c;
            Objects.requireNonNull(interfaceC1360d);
            aVar.a(new r4.a.InterfaceC0206a() { // from class: p4.i
                @Override // r4.a.InterfaceC0206a
                public final Object execute() {
                    return Integer.valueOf(interfaceC1360d.m());
                }
            });
            if (rVar.k()) {
                rVar.l(oVar, i5);
            } else {
                rVar.f19367f.a(new r4.a.InterfaceC0206a() { // from class: p4.j
                    @Override // r4.a.InterfaceC0206a
                    public final Object execute() {
                        return r.f(this.f19343a, oVar, i5);
                    }
                });
            }
        } catch (SynchronizationException unused) {
            rVar.f19365d.b(oVar, i5 + 1);
        } finally {
            runnable.run();
        }
    }

    public i4.i j(j4.m mVar) {
        r4.a aVar = this.f19367f;
        final InterfaceC1359c interfaceC1359c = this.f19370i;
        Objects.requireNonNull(interfaceC1359c);
        return mVar.b(i4.i.a().i(this.f19368g.a()).k(this.f19369h.a()).j("GDT_CLIENT_METRICS").h(new i4.h(g4.c.b("proto"), ((l4.a) aVar.a(new r4.a.InterfaceC0206a() { // from class: p4.h
            @Override // r4.a.InterfaceC0206a
            public final Object execute() {
                return interfaceC1359c.i();
            }
        })).f())).d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f19362a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public j4.g l(final i4.o oVar, int i5) {
        j4.g gVarA;
        j4.m mVar = this.f19363b.get(oVar.b());
        j4.g gVarE = j4.g.e(0L);
        final long j5 = 0;
        while (((Boolean) this.f19367f.a(new r4.a.InterfaceC0206a() { // from class: p4.k
            @Override // r4.a.InterfaceC0206a
            public final Object execute() {
                return Boolean.valueOf(this.f19346a.f19364c.o0(oVar));
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f19367f.a(new r4.a.InterfaceC0206a() { // from class: p4.l
                @Override // r4.a.InterfaceC0206a
                public final Object execute() {
                    return this.f19348a.f19364c.C0(oVar);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return gVarE;
            }
            if (mVar == null) {
                m4.a.a("Uploader", "Unknown backend for %s, deleting event batch for it...", oVar);
                gVarA = j4.g.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC1367k) it.next()).b());
                }
                if (oVar.e()) {
                    arrayList.add(this.j(mVar));
                }
                gVarA = mVar.a(j4.f.a().b(arrayList).c(oVar.c()).a());
            }
            gVarE = gVarA;
            if (gVarE.c() == j4.g.a.TRANSIENT_ERROR) {
                final r rVar = this;
                final i4.o oVar2 = oVar;
                this.f19367f.a(new r4.a.InterfaceC0206a() { // from class: p4.m
                    @Override // r4.a.InterfaceC0206a
                    public final Object execute() {
                        return r.b(this.f19350a, iterable, oVar2, j5);
                    }
                });
                rVar.f19365d.a(oVar2, i5 + 1, true);
                return gVarE;
            }
            final r rVar2 = this;
            i4.o oVar3 = oVar;
            rVar2.f19367f.a(new r4.a.InterfaceC0206a() { // from class: p4.n
                @Override // r4.a.InterfaceC0206a
                public final Object execute() {
                    return r.e(this.f19354a, iterable);
                }
            });
            if (gVarE.c() == j4.g.a.OK) {
                long jMax = Math.max(j5, gVarE.b());
                if (oVar3.e()) {
                    rVar2.f19367f.a(new r4.a.InterfaceC0206a() { // from class: p4.o
                        @Override // r4.a.InterfaceC0206a
                        public final Object execute() {
                            return r.c(this.f19356a);
                        }
                    });
                }
                j5 = jMax;
            } else if (gVarE.c() == j4.g.a.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strJ = ((AbstractC1367k) it2.next()).b().j();
                    if (map.containsKey(strJ)) {
                        map.put(strJ, Integer.valueOf(((Integer) map.get(strJ)).intValue() + 1));
                    } else {
                        map.put(strJ, 1);
                    }
                }
                rVar2.f19367f.a(new r4.a.InterfaceC0206a() { // from class: p4.p
                    @Override // r4.a.InterfaceC0206a
                    public final Object execute() {
                        return r.h(this.f19357a, map);
                    }
                });
            }
            this = rVar2;
            oVar = oVar3;
        }
        final r rVar3 = this;
        final i4.o oVar4 = oVar;
        rVar3.f19367f.a(new r4.a.InterfaceC0206a() { // from class: p4.q
            @Override // r4.a.InterfaceC0206a
            public final Object execute() {
                return r.g(this.f19359a, oVar4, j5);
            }
        });
        return gVarE;
    }

    public void m(final i4.o oVar, final int i5, final Runnable runnable) {
        this.f19366e.execute(new Runnable() { // from class: p4.g
            @Override // java.lang.Runnable
            public final void run() {
                r.i(this.f19337a, oVar, i5, runnable);
            }
        });
    }
}
