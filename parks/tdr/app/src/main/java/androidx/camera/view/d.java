package androidx.camera.view;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p098u.InterfaceC1393n;
import p098u.O;
import p112x.AbstractC1447h;
import p112x.InterfaceC1463y;
import p112x.InterfaceC1464z;
import p112x.c0;

/* JADX INFO: compiled from: PreviewStreamStateObserver.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class d implements c0.a<InterfaceC1464z.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1463y f7736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.p005lifecycle.t<PreviewView.e> f7737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PreviewView.e f7738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f7739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    com.google.common.util.concurrent.f<Void> f7740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7741f = false;

    /* JADX INFO: compiled from: PreviewStreamStateObserver.java */
    class a implements A.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f7742a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC1393n f7743b;

        a(List list, InterfaceC1393n interfaceC1393n) {
            this.f7742a = list;
            this.f7743b = interfaceC1393n;
        }

        @Override // A.c
        public void a(Throwable th) {
            d.this.f7740e = null;
            if (this.f7742a.isEmpty()) {
                return;
            }
            Iterator it = this.f7742a.iterator();
            while (it.hasNext()) {
                ((InterfaceC1463y) this.f7743b).h((AbstractC1447h) it.next());
            }
            this.f7742a.clear();
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r5) {
            d.this.f7740e = null;
        }
    }

    /* JADX INFO: compiled from: PreviewStreamStateObserver.java */
    class b extends AbstractC1447h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f7745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC1393n f7746b;

        b(androidx.concurrent.futures.c.a aVar, InterfaceC1393n interfaceC1393n) {
            this.f7745a = aVar;
            this.f7746b = interfaceC1393n;
        }

        @Override // p112x.AbstractC1447h
        public void b(int i5, p112x.r rVar) {
            this.f7745a.c(null);
            ((InterfaceC1463y) this.f7746b).h(this);
        }
    }

    d(InterfaceC1463y interfaceC1463y, androidx.p005lifecycle.t<PreviewView.e> tVar, i iVar) {
        this.f7736a = interfaceC1463y;
        this.f7737b = tVar;
        this.f7739d = iVar;
        synchronized (this) {
            this.f7738c = tVar.e();
        }
    }

    public static /* synthetic */ Object b(d dVar, InterfaceC1393n interfaceC1393n, List list, androidx.concurrent.futures.c.a aVar) {
        dVar.getClass();
        b bVar = dVar.new b(aVar, interfaceC1393n);
        list.add(bVar);
        ((InterfaceC1463y) interfaceC1393n).c(p122z.a.a(), bVar);
        return "waitForCaptureResult";
    }

    public static /* synthetic */ Void d(d dVar, Void r5) {
        dVar.getClass();
        dVar.i(PreviewView.e.STREAMING);
        return null;
    }

    private void e() {
        com.google.common.util.concurrent.f<Void> fVar = this.f7740e;
        if (fVar != null) {
            fVar.cancel(false);
            this.f7740e = null;
        }
    }

    private void h(InterfaceC1393n interfaceC1393n) {
        i(PreviewView.e.IDLE);
        ArrayList arrayList = new ArrayList();
        A.d dVarE = A.d.a(j(interfaceC1393n, arrayList)).f(new A.a() { // from class: androidx.camera.view.a
            @Override // A.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                return this.f7731a.f7739d.i();
            }
        }, p122z.a.a()).e(new p051k.a() { // from class: androidx.camera.view.b
            @Override // p051k.a
            public final Object apply(Object obj) {
                return d.d(this.f7732a, (Void) obj);
            }
        }, p122z.a.a());
        this.f7740e = dVarE;
        A.n.j(dVarE, new a(arrayList, interfaceC1393n), p122z.a.a());
    }

    private com.google.common.util.concurrent.f<Void> j(final InterfaceC1393n interfaceC1393n, final List<AbstractC1447h> list) {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: androidx.camera.view.c
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return d.b(this.f7733a, interfaceC1393n, list, aVar);
            }
        });
    }

    void f() {
        e();
    }

    @Override // x.c0.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void a(InterfaceC1464z.a aVar) {
        if (aVar == InterfaceC1464z.a.CLOSING || aVar == InterfaceC1464z.a.CLOSED || aVar == InterfaceC1464z.a.RELEASING || aVar == InterfaceC1464z.a.RELEASED) {
            i(PreviewView.e.IDLE);
            if (this.f7741f) {
                this.f7741f = false;
                e();
                return;
            }
            return;
        }
        if ((aVar == InterfaceC1464z.a.OPENING || aVar == InterfaceC1464z.a.OPEN || aVar == InterfaceC1464z.a.PENDING_OPEN) && !this.f7741f) {
            h(this.f7736a);
            this.f7741f = true;
        }
    }

    void i(PreviewView.e eVar) {
        synchronized (this) {
            try {
                if (this.f7738c.equals(eVar)) {
                    return;
                }
                this.f7738c = eVar;
                O.a("StreamStateObserver", "Update Preview stream state to " + eVar);
                this.f7737b.m(eVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // x.c0.a
    public void onError(Throwable th) {
        f();
        i(PreviewView.e.IDLE);
    }
}
