package androidx.camera.view;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p261u.InterfaceC5142n;
import p261u.O;
import p300x.AbstractC5660h;
import p300x.InterfaceC5676y;
import p300x.InterfaceC5677z;
import p300x.c0;

/* JADX INFO: compiled from: PreviewStreamStateObserver.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class d implements c0.a<InterfaceC5677z.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC5676y f17088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.p013lifecycle.t<PreviewView.e> f17089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PreviewView.e f17090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f17091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    com.google.common.util.concurrent.f<Void> f17092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f17093f = false;

    /* JADX INFO: compiled from: PreviewStreamStateObserver.java */
    class a implements A.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f17094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC5142n f17095b;

        a(List list, InterfaceC5142n interfaceC5142n) {
            this.f17094a = list;
            this.f17095b = interfaceC5142n;
        }

        @Override // A.c
        public void a(Throwable th) {
            d.this.f17092e = null;
            if (this.f17094a.isEmpty()) {
                return;
            }
            Iterator it = this.f17094a.iterator();
            while (it.hasNext()) {
                ((InterfaceC5676y) this.f17095b).h((AbstractC5660h) it.next());
            }
            this.f17094a.clear();
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            d.this.f17092e = null;
        }
    }

    /* JADX INFO: compiled from: PreviewStreamStateObserver.java */
    class b extends AbstractC5660h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f17097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC5142n f17098b;

        b(androidx.concurrent.futures.c.a aVar, InterfaceC5142n interfaceC5142n) {
            this.f17097a = aVar;
            this.f17098b = interfaceC5142n;
        }

        @Override // p300x.AbstractC5660h
        public void b(int i10, p300x.r rVar) {
            this.f17097a.c(null);
            ((InterfaceC5676y) this.f17098b).h(this);
        }
    }

    d(InterfaceC5676y interfaceC5676y, androidx.p013lifecycle.t<PreviewView.e> tVar, i iVar) {
        this.f17088a = interfaceC5676y;
        this.f17089b = tVar;
        this.f17091d = iVar;
        synchronized (this) {
            this.f17090c = tVar.e();
        }
    }

    public static /* synthetic */ Object b(d dVar, InterfaceC5142n interfaceC5142n, List list, androidx.concurrent.futures.c.a aVar) {
        dVar.getClass();
        b bVar = dVar.new b(aVar, interfaceC5142n);
        list.add(bVar);
        ((InterfaceC5676y) interfaceC5142n).c(p326z.a.a(), bVar);
        return "waitForCaptureResult";
    }

    public static /* synthetic */ Void d(d dVar, Void r10) {
        dVar.getClass();
        dVar.i(PreviewView.e.STREAMING);
        return null;
    }

    private void e() {
        com.google.common.util.concurrent.f<Void> fVar = this.f17092e;
        if (fVar != null) {
            fVar.cancel(false);
            this.f17092e = null;
        }
    }

    private void h(InterfaceC5142n interfaceC5142n) {
        i(PreviewView.e.IDLE);
        ArrayList arrayList = new ArrayList();
        A.d dVarD = A.d.a(j(interfaceC5142n, arrayList)).e(new A.a() { // from class: androidx.camera.view.a
            @Override // A.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                return this.f17083a.f17091d.i();
            }
        }, p326z.a.a()).d(new p131k.a() { // from class: androidx.camera.view.b
            @Override // p131k.a
            public final Object apply(Object obj) {
                return d.d(this.f17084a, (Void) obj);
            }
        }, p326z.a.a());
        this.f17092e = dVarD;
        A.n.j(dVarD, new a(arrayList, interfaceC5142n), p326z.a.a());
    }

    private com.google.common.util.concurrent.f<Void> j(final InterfaceC5142n interfaceC5142n, final List<AbstractC5660h> list) {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: androidx.camera.view.c
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return d.b(this.f17085a, interfaceC5142n, list, aVar);
            }
        });
    }

    void f() {
        e();
    }

    @Override // x.c0.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void a(InterfaceC5677z.a aVar) {
        if (aVar == InterfaceC5677z.a.CLOSING || aVar == InterfaceC5677z.a.CLOSED || aVar == InterfaceC5677z.a.RELEASING || aVar == InterfaceC5677z.a.RELEASED) {
            i(PreviewView.e.IDLE);
            if (this.f17093f) {
                this.f17093f = false;
                e();
                return;
            }
            return;
        }
        if ((aVar == InterfaceC5677z.a.OPENING || aVar == InterfaceC5677z.a.OPEN || aVar == InterfaceC5677z.a.PENDING_OPEN) && !this.f17093f) {
            h(this.f17088a);
            this.f17093f = true;
        }
    }

    void i(PreviewView.e eVar) {
        synchronized (this) {
            try {
                if (this.f17090c.equals(eVar)) {
                    return;
                }
                this.f17090c = eVar;
                O.a("StreamStateObserver", "Update Preview stream state to " + eVar);
                this.f17089b.m(eVar);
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
