package p188o4;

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
import p097h4.h;
import p097h4.i;
import p097h4.o;
import p110i4.e;
import p110i4.f;
import p110i4.g;
import p110i4.m;
import p136k4.c;
import p201p4.AbstractC4794k;
import p201p4.InterfaceC4786c;
import p201p4.InterfaceC4787d;
import p214q4.a;

/* JADX INFO: compiled from: Uploader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f49301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f49302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC4787d f49303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x f49304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f49305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f49306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p227r4.a f49307g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p227r4.a f49308h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final InterfaceC4786c f49309i;

    @p139k7.a
    public r(Context context, e eVar, InterfaceC4787d interfaceC4787d, x xVar, Executor executor, a aVar, p227r4.a aVar2, p227r4.a aVar3, InterfaceC4786c interfaceC4786c) {
        this.f49301a = context;
        this.f49302b = eVar;
        this.f49303c = interfaceC4787d;
        this.f49304d = xVar;
        this.f49305e = executor;
        this.f49306f = aVar;
        this.f49307g = aVar2;
        this.f49308h = aVar3;
        this.f49309i = interfaceC4786c;
    }

    public static /* synthetic */ Object b(r rVar, Iterable iterable, o oVar, long j10) {
        rVar.f49303c.f0(iterable);
        rVar.f49303c.E(oVar, rVar.f49307g.a() + j10);
        return null;
    }

    public static /* synthetic */ Object c(r rVar) {
        rVar.f49309i.c();
        return null;
    }

    public static /* synthetic */ Object e(r rVar, Iterable iterable) {
        rVar.f49303c.o(iterable);
        return null;
    }

    public static /* synthetic */ Object f(r rVar, o oVar, int i10) {
        rVar.f49304d.b(oVar, i10 + 1);
        return null;
    }

    public static /* synthetic */ Object g(r rVar, o oVar, long j10) {
        rVar.f49303c.E(oVar, rVar.f49307g.a() + j10);
        return null;
    }

    public static /* synthetic */ Object h(r rVar, Map map) {
        rVar.getClass();
        for (Map.Entry entry : map.entrySet()) {
            rVar.f49309i.a(((Integer) entry.getValue()).intValue(), c.b.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    public static /* synthetic */ void i(final r rVar, final o oVar, final int i10, Runnable runnable) {
        rVar.getClass();
        try {
            a aVar = rVar.f49306f;
            final InterfaceC4787d interfaceC4787d = rVar.f49303c;
            Objects.requireNonNull(interfaceC4787d);
            aVar.h(new a.InterfaceC0472a() { // from class: o4.i
                @Override // p214q4.a.InterfaceC0472a
                public final Object execute() {
                    return Integer.valueOf(interfaceC4787d.n());
                }
            });
            if (rVar.k()) {
                rVar.l(oVar, i10);
            } else {
                rVar.f49306f.h(new a.InterfaceC0472a() { // from class: o4.j
                    @Override // p214q4.a.InterfaceC0472a
                    public final Object execute() {
                        return r.f(this.f49282a, oVar, i10);
                    }
                });
            }
        } catch (SynchronizationException unused) {
            rVar.f49304d.b(oVar, i10 + 1);
        } finally {
            runnable.run();
        }
    }

    public i j(m mVar) {
        a aVar = this.f49306f;
        final InterfaceC4786c interfaceC4786c = this.f49309i;
        Objects.requireNonNull(interfaceC4786c);
        return mVar.a(i.a().i(this.f49307g.a()).k(this.f49308h.a()).j("GDT_CLIENT_METRICS").h(new h(p071f4.c.b("proto"), ((p136k4.a) aVar.h(new a.InterfaceC0472a() { // from class: o4.h
            @Override // p214q4.a.InterfaceC0472a
            public final Object execute() {
                return interfaceC4786c.i();
            }
        })).f())).d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f49301a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public g l(final o oVar, int i10) {
        g gVarB;
        m mVar = this.f49302b.get(oVar.b());
        g gVarE = g.e(0L);
        final long j10 = 0;
        while (((Boolean) this.f49306f.h(new a.InterfaceC0472a() { // from class: o4.k
            @Override // p214q4.a.InterfaceC0472a
            public final Object execute() {
                return Boolean.valueOf(this.f49285a.f49303c.x(oVar));
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f49306f.h(new a.InterfaceC0472a() { // from class: o4.l
                @Override // p214q4.a.InterfaceC0472a
                public final Object execute() {
                    return this.f49287a.f49303c.z0(oVar);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return gVarE;
            }
            if (mVar == null) {
                p150l4.a.a("Uploader", "Unknown backend for %s, deleting event batch for it...", oVar);
                gVarB = g.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC4794k) it.next()).b());
                }
                if (oVar.e()) {
                    arrayList.add(this.j(mVar));
                }
                gVarB = mVar.b(f.a().b(arrayList).c(oVar.c()).a());
            }
            gVarE = gVarB;
            if (gVarE.c() == g.a.TRANSIENT_ERROR) {
                final r rVar = this;
                final o oVar2 = oVar;
                this.f49306f.h(new a.InterfaceC0472a() { // from class: o4.m
                    @Override // p214q4.a.InterfaceC0472a
                    public final Object execute() {
                        return r.b(this.f49289a, iterable, oVar2, j10);
                    }
                });
                rVar.f49304d.a(oVar2, i10 + 1, true);
                return gVarE;
            }
            final r rVar2 = this;
            o oVar3 = oVar;
            rVar2.f49306f.h(new a.InterfaceC0472a() { // from class: o4.n
                @Override // p214q4.a.InterfaceC0472a
                public final Object execute() {
                    return r.e(this.f49293a, iterable);
                }
            });
            if (gVarE.c() == g.a.OK) {
                long jMax = Math.max(j10, gVarE.b());
                if (oVar3.e()) {
                    rVar2.f49306f.h(new a.InterfaceC0472a() { // from class: o4.o
                        @Override // p214q4.a.InterfaceC0472a
                        public final Object execute() {
                            return r.c(this.f49295a);
                        }
                    });
                }
                j10 = jMax;
            } else if (gVarE.c() == g.a.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strJ = ((AbstractC4794k) it2.next()).b().j();
                    if (map.containsKey(strJ)) {
                        map.put(strJ, Integer.valueOf(((Integer) map.get(strJ)).intValue() + 1));
                    } else {
                        map.put(strJ, 1);
                    }
                }
                rVar2.f49306f.h(new a.InterfaceC0472a() { // from class: o4.p
                    @Override // p214q4.a.InterfaceC0472a
                    public final Object execute() {
                        return r.h(this.f49296a, map);
                    }
                });
            }
            this = rVar2;
            oVar = oVar3;
        }
        final r rVar3 = this;
        final o oVar4 = oVar;
        rVar3.f49306f.h(new a.InterfaceC0472a() { // from class: o4.q
            @Override // p214q4.a.InterfaceC0472a
            public final Object execute() {
                return r.g(this.f49298a, oVar4, j10);
            }
        });
        return gVarE;
    }

    public void m(final o oVar, final int i10, final Runnable runnable) {
        this.f49305e.execute(new Runnable() { // from class: o4.g
            @Override // java.lang.Runnable
            public final void run() {
                r.i(this.f49276a, oVar, i10, runnable);
            }
        });
    }
}
