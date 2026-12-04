package p066n;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Log;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.i;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p070o.k;
import p084r.A;
import p084r.B;
import p084r.n;
import p098u.G;
import p098u.O;
import p108w.InterfaceC1414j;
import p112x.AbstractC1447h;
import p112x.C1449j;
import p112x.C1457s;
import p112x.H;
import p112x.k0;
import p112x.r;

/* JADX INFO: compiled from: Camera2CapturePipeline.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1271t f18591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f18592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f18593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k0 f18594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f18595e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ScheduledExecutorService f18596f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f18597g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f18598h = 1;

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C1271t f18599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n f18600b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f18601c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f18602d = false;

        a(C1271t c1271t, int i5, n nVar) {
            this.f18599a = c1271t;
            this.f18601c = i5;
            this.f18600b = nVar;
        }

        public static /* synthetic */ Object e(a aVar, androidx.concurrent.futures.c.a aVar2) {
            aVar.f18599a.z().y(aVar2);
            aVar.f18600b.b();
            return "AePreCapture";
        }

        @Override // n.Z.e
        public com.google.common.util.concurrent.f<Boolean> a(TotalCaptureResult totalCaptureResult) {
            if (!Z.e(this.f18601c, totalCaptureResult)) {
                return A.n.p(Boolean.FALSE);
            }
            O.a("Camera2CapturePipeline", "Trigger AE");
            this.f18602d = true;
            return A.d.a(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: n.X
                @Override // androidx.concurrent.futures.c.InterfaceC0083c
                public final Object a(c.a aVar) {
                    return Z.a.e(this.f18582a, aVar);
                }
            })).e(new p051k.a() { // from class: n.Y
                @Override // p051k.a
                public final Object apply(Object obj) {
                    return Boolean.TRUE;
                }
            }, p122z.a.a());
        }

        @Override // n.Z.e
        public boolean b() {
            return this.f18601c == 0;
        }

        @Override // n.Z.e
        public void c() {
            if (this.f18602d) {
                O.a("Camera2CapturePipeline", "cancel TriggerAePreCapture");
                this.f18599a.z().h(false, true);
                this.f18600b.a();
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C1271t f18603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f18604b = false;

        b(C1271t c1271t) {
            this.f18603a = c1271t;
        }

        @Override // n.Z.e
        public com.google.common.util.concurrent.f<Boolean> a(TotalCaptureResult totalCaptureResult) {
            Integer num;
            int iIntValue;
            com.google.common.util.concurrent.f<Boolean> fVarP = A.n.p(Boolean.TRUE);
            if (totalCaptureResult != null && (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)) != null && ((iIntValue = num.intValue()) == 1 || iIntValue == 2)) {
                O.a("Camera2CapturePipeline", "TriggerAf? AF mode auto");
                Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num2 != null && num2.intValue() == 0) {
                    O.a("Camera2CapturePipeline", "Trigger AF");
                    this.f18604b = true;
                    this.f18603a.z().z(null, false);
                }
            }
            return fVarP;
        }

        @Override // n.Z.e
        public boolean b() {
            return true;
        }

        @Override // n.Z.e
        public void c() {
            if (this.f18604b) {
                O.a("Camera2CapturePipeline", "cancel TriggerAF");
                this.f18603a.z().h(true, false);
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class c implements InterfaceC1414j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f18605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f18606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f18607c;

        c(d dVar, Executor executor, int i5) {
            this.f18606b = dVar;
            this.f18605a = executor;
            this.f18607c = i5;
        }

        public static /* synthetic */ Object c(c cVar, androidx.concurrent.futures.c.a aVar) {
            cVar.f18606b.j();
            aVar.c(null);
            return "invokePostCaptureFuture";
        }

        public static /* synthetic */ Void d(TotalCaptureResult totalCaptureResult) {
            return null;
        }

        @Override // p108w.InterfaceC1414j
        public com.google.common.util.concurrent.f<Void> a() {
            O.a("Camera2CapturePipeline", "invokePreCapture");
            return A.d.a(this.f18606b.k(this.f18607c)).e(new p051k.a() { // from class: n.b0
                @Override // p051k.a
                public final Object apply(Object obj) {
                    return Z.c.d((TotalCaptureResult) obj);
                }
            }, this.f18605a);
        }

        @Override // p108w.InterfaceC1414j
        public com.google.common.util.concurrent.f<Void> b() {
            return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: n.a0
                @Override // androidx.concurrent.futures.c.InterfaceC0083c
                public final Object a(c.a aVar) {
                    return Z.c.c(this.f18648a, aVar);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f18608j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final long f18609k;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f18610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f18611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ScheduledExecutorService f18612c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final C1271t f18613d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final n f18614e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f18615f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f18616g = f18608j;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final List<e> f18617h = new ArrayList();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final e f18618i = new a();

        /* JADX INFO: compiled from: Camera2CapturePipeline.java */
        class a implements e {
            a() {
            }

            @Override // n.Z.e
            public com.google.common.util.concurrent.f<Boolean> a(TotalCaptureResult totalCaptureResult) {
                ArrayList arrayList = new ArrayList();
                Iterator<e> it = d.this.f18617h.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().a(totalCaptureResult));
                }
                return A.n.x(A.n.k(arrayList), new p051k.a() { // from class: n.i0
                    @Override // p051k.a
                    public final Object apply(Object obj) {
                        return Boolean.valueOf(((List) obj).contains(Boolean.TRUE));
                    }
                }, p122z.a.a());
            }

            @Override // n.Z.e
            public boolean b() {
                Iterator<e> it = d.this.f18617h.iterator();
                while (it.hasNext()) {
                    if (it.next().b()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // n.Z.e
            public void c() {
                Iterator<e> it = d.this.f18617h.iterator();
                while (it.hasNext()) {
                    it.next().c();
                }
            }
        }

        /* JADX INFO: compiled from: Camera2CapturePipeline.java */
        class b extends AbstractC1447h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.concurrent.futures.c.a f18620a;

            b(androidx.concurrent.futures.c.a aVar) {
                this.f18620a = aVar;
            }

            @Override // p112x.AbstractC1447h
            public void a(int i5) {
                this.f18620a.f(new ImageCaptureException(3, "Capture request is cancelled because camera is closed", null));
            }

            @Override // p112x.AbstractC1447h
            public void b(int i5, r rVar) {
                this.f18620a.c(null);
            }

            @Override // p112x.AbstractC1447h
            public void c(int i5, C1449j c1449j) {
                this.f18620a.f(new ImageCaptureException(2, "Capture request failed with reason " + c1449j.b(), null));
            }
        }

        static {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            f18608j = timeUnit.toNanos(1L);
            f18609k = timeUnit.toNanos(5L);
        }

        d(int i5, Executor executor, ScheduledExecutorService scheduledExecutorService, C1271t c1271t, boolean z4, n nVar) {
            this.f18610a = i5;
            this.f18611b = executor;
            this.f18612c = scheduledExecutorService;
            this.f18613d = c1271t;
            this.f18615f = z4;
            this.f18614e = nVar;
        }

        public static /* synthetic */ com.google.common.util.concurrent.f a(d dVar, int i5, TotalCaptureResult totalCaptureResult) {
            dVar.getClass();
            if (Z.e(i5, totalCaptureResult)) {
                dVar.l(f18609k);
            }
            return dVar.f18618i.a(totalCaptureResult);
        }

        public static /* synthetic */ com.google.common.util.concurrent.f d(d dVar, Boolean bool) {
            dVar.getClass();
            return Boolean.TRUE.equals(bool) ? Z.i(dVar.f18616g, dVar.f18612c, dVar.f18613d, new f.a() { // from class: n.c0
                @Override // n.Z.f.a
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    return Z.d(totalCaptureResult, false);
                }
            }) : A.n.p(null);
        }

        public static /* synthetic */ Object e(d dVar, i.a aVar, androidx.concurrent.futures.c.a aVar2) {
            dVar.getClass();
            aVar.c(dVar.new b(aVar2));
            return "submitStillCapture";
        }

        private void g(i.a aVar) {
            p061m.a.C0191a c0191a = new p061m.a.C0191a();
            c0191a.f(CaptureRequest.CONTROL_AE_MODE, 3);
            aVar.e(c0191a.c());
        }

        private void h(i.a aVar, i iVar) {
            int i5;
            if (this.f18610a != 3 || this.f18615f) {
                i5 = (iVar.k() == -1 || iVar.k() == 5) ? 2 : -1;
            } else {
                i5 = 4;
            }
            if (i5 != -1) {
                aVar.u(i5);
            }
        }

        private void l(long j5) {
            this.f18616g = j5;
        }

        void f(e eVar) {
            this.f18617h.add(eVar);
        }

        com.google.common.util.concurrent.f<List<Void>> i(final List<i> list, final int i5) {
            A.d dVarF = A.d.a(k(i5)).f(new A.a() { // from class: n.d0
                @Override // A.a
                public final f apply(Object obj) {
                    return this.f18703a.m(list, i5);
                }
            }, this.f18611b);
            dVarF.b(new Runnable() { // from class: n.e0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18709a.j();
                }
            }, this.f18611b);
            return dVarF;
        }

        public void j() {
            this.f18618i.c();
        }

        public com.google.common.util.concurrent.f<TotalCaptureResult> k(final int i5) {
            com.google.common.util.concurrent.f<TotalCaptureResult> fVarP = A.n.p(null);
            if (this.f18617h.isEmpty()) {
                return fVarP;
            }
            return A.d.a(this.f18618i.b() ? Z.j(this.f18613d, null) : A.n.p(null)).f(new A.a() { // from class: n.g0
                @Override // A.a
                public final f apply(Object obj) {
                    return Z.d.a(this.f18729a, i5, (TotalCaptureResult) obj);
                }
            }, this.f18611b).f(new A.a() { // from class: n.h0
                @Override // A.a
                public final f apply(Object obj) {
                    return Z.d.d(this.f18756a, (Boolean) obj);
                }
            }, this.f18611b);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public com.google.common.util.concurrent.f<List<Void>> m(List<i> list, int i5) {
            androidx.camera.core.n nVarE;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (i iVar : list) {
                final i.a aVarK = i.a.k(iVar);
                r rVarA = (iVar.k() != 5 || this.f18613d.K().g() || this.f18613d.K().b() || (nVarE = this.f18613d.K().e()) == null || !this.f18613d.K().f(nVarE)) ? null : C1457s.a(nVarE.J0());
                if (rVarA != null) {
                    aVarK.o(rVarA);
                } else {
                    h(aVarK, iVar);
                }
                if (this.f18614e.c(i5)) {
                    g(aVarK);
                }
                arrayList.add(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: n.f0
                    @Override // androidx.concurrent.futures.c.InterfaceC0083c
                    public final Object a(c.a aVar) {
                        return Z.d.e(this.f18720a, aVarK, aVar);
                    }
                }));
                arrayList2.add(aVarK.h());
            }
            this.f18613d.Y(arrayList2);
            return A.n.k(arrayList);
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    interface e {
        com.google.common.util.concurrent.f<Boolean> a(TotalCaptureResult totalCaptureResult);

        boolean b();

        void c();
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class f implements C1271t.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private androidx.concurrent.futures.c.a<TotalCaptureResult> f18622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.common.util.concurrent.f<TotalCaptureResult> f18623b = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: n.j0
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(c.a aVar) {
                return Z.f.b(this.f18769a, aVar);
            }
        });

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a f18624c;

        /* JADX INFO: compiled from: Camera2CapturePipeline.java */
        interface a {
            boolean a(TotalCaptureResult totalCaptureResult);
        }

        f(a aVar) {
            this.f18624c = aVar;
        }

        public static /* synthetic */ Object b(f fVar, androidx.concurrent.futures.c.a aVar) {
            fVar.f18622a = aVar;
            return "waitFor3AResult";
        }

        @Override // p066n.C1271t.c
        public boolean a(TotalCaptureResult totalCaptureResult) {
            a aVar = this.f18624c;
            if (aVar != null && !aVar.a(totalCaptureResult)) {
                return false;
            }
            this.f18622a.c(totalCaptureResult);
            return true;
        }

        public com.google.common.util.concurrent.f<TotalCaptureResult> c() {
            return this.f18623b;
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class g implements e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f18625f = TimeUnit.SECONDS.toNanos(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C1271t f18626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f18627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ScheduledExecutorService f18628c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final G.i f18629d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final A f18630e;

        g(C1271t c1271t, Executor executor, ScheduledExecutorService scheduledExecutorService, A a5) {
            this.f18626a = c1271t;
            this.f18627b = executor;
            this.f18628c = scheduledExecutorService;
            this.f18630e = a5;
            G.i iVarA = c1271t.A();
            Objects.requireNonNull(iVarA);
            this.f18629d = iVarA;
        }

        public static /* synthetic */ void d(g gVar, AtomicReference atomicReference, androidx.concurrent.futures.c.a aVar) {
            gVar.getClass();
            O.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: invoking applyScreenFlashUi");
            gVar.f18629d.a(System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(3L), (G.j) atomicReference.get());
            aVar.c(null);
        }

        public static /* synthetic */ com.google.common.util.concurrent.f h(final g gVar, Void r5) {
            gVar.getClass();
            return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: n.w0
                @Override // androidx.concurrent.futures.c.InterfaceC0083c
                public final Object a(c.a aVar) {
                    return Z.g.l(this.f18889a, aVar);
                }
            });
        }

        public static /* synthetic */ Object j(final g gVar, final AtomicReference atomicReference, final androidx.concurrent.futures.c.a aVar) {
            gVar.getClass();
            p122z.a.d().execute(new Runnable() { // from class: n.x0
                @Override // java.lang.Runnable
                public final void run() {
                    Z.g.d(this.f18903a, atomicReference, aVar);
                }
            });
            return "OnScreenFlashStart";
        }

        public static /* synthetic */ void k(androidx.concurrent.futures.c.a aVar) {
            O.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: UI change applied");
            aVar.c(null);
        }

        public static /* synthetic */ Object l(g gVar, androidx.concurrent.futures.c.a aVar) {
            if (!gVar.f18630e.a()) {
                aVar.c(null);
                return "EnableTorchInternal";
            }
            O.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: enable torch");
            gVar.f18626a.x(true);
            aVar.c(null);
            return "EnableTorchInternal";
        }

        public static /* synthetic */ Object n(AtomicReference atomicReference, final androidx.concurrent.futures.c.a aVar) {
            atomicReference.set(new G.j() { // from class: n.m0
                @Override // u.G.j
                public final void a() {
                    Z.g.k(aVar);
                }
            });
            return "OnScreenFlashUiApplied";
        }

        public static /* synthetic */ com.google.common.util.concurrent.f p(g gVar, com.google.common.util.concurrent.f fVar, Object obj) {
            gVar.getClass();
            return A.n.r(TimeUnit.SECONDS.toMillis(3L), gVar.f18628c, null, true, fVar);
        }

        @Override // n.Z.e
        public com.google.common.util.concurrent.f<Boolean> a(TotalCaptureResult totalCaptureResult) {
            O.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture");
            final AtomicReference atomicReference = new AtomicReference();
            final com.google.common.util.concurrent.f fVarA = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: n.k0
                @Override // androidx.concurrent.futures.c.InterfaceC0083c
                public final Object a(c.a aVar) {
                    return Z.g.n(atomicReference, aVar);
                }
            });
            return A.d.a(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: n.p0
                @Override // androidx.concurrent.futures.c.InterfaceC0083c
                public final Object a(c.a aVar) {
                    return Z.g.j(this.f18798a, atomicReference, aVar);
                }
            })).f(new A.a() { // from class: n.q0
                @Override // A.a
                public final f apply(Object obj) {
                    return this.f18806a.f18626a.z().n(true);
                }
            }, this.f18627b).f(new A.a() { // from class: n.r0
                @Override // A.a
                public final f apply(Object obj) {
                    return Z.g.h(this.f18838a, (Void) obj);
                }
            }, this.f18627b).f(new A.a() { // from class: n.s0
                @Override // A.a
                public final f apply(Object obj) {
                    return Z.g.p(this.f18841a, fVarA, obj);
                }
            }, this.f18627b).f(new A.a() { // from class: n.t0
                @Override // A.a
                public final f apply(Object obj) {
                    return this.f18874a.f18626a.z().x();
                }
            }, this.f18627b).f(new A.a() { // from class: n.u0
                @Override // A.a
                public final f apply(Object obj) {
                    Z.g gVar = this.f18877a;
                    return Z.i(Z.g.f18625f, gVar.f18628c, gVar.f18626a, new Z.f.a() { // from class: n.l0
                        @Override // n.Z.f.a
                        public final boolean a(TotalCaptureResult totalCaptureResult2) {
                            return Z.d(totalCaptureResult2, false);
                        }
                    });
                }
            }, this.f18627b).e(new p051k.a() { // from class: n.v0
                @Override // p051k.a
                public final Object apply(Object obj) {
                    return Boolean.FALSE;
                }
            }, p122z.a.a());
        }

        @Override // n.Z.e
        public boolean b() {
            return false;
        }

        @Override // n.Z.e
        public void c() {
            O.a("Camera2CapturePipeline", "ScreenFlashTask#postCapture");
            if (this.f18630e.a()) {
                this.f18626a.x(false);
            }
            this.f18626a.z().n(false).b(new Runnable() { // from class: n.n0
                @Override // java.lang.Runnable
                public final void run() {
                    Log.d("Camera2CapturePipeline", "enableExternalFlashAeMode disabled");
                }
            }, this.f18627b);
            this.f18626a.z().h(false, true);
            ScheduledExecutorService scheduledExecutorServiceD = p122z.a.d();
            final G.i iVar = this.f18629d;
            Objects.requireNonNull(iVar);
            scheduledExecutorServiceD.execute(new Runnable() { // from class: n.o0
                @Override // java.lang.Runnable
                public final void run() {
                    iVar.clear();
                }
            });
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class h implements e {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f18631g = TimeUnit.SECONDS.toNanos(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C1271t f18632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f18633b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f18634c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Executor f18635d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ScheduledExecutorService f18636e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f18637f;

        h(C1271t c1271t, int i5, Executor executor, ScheduledExecutorService scheduledExecutorService, boolean z4) {
            this.f18632a = c1271t;
            this.f18633b = i5;
            this.f18635d = executor;
            this.f18636e = scheduledExecutorService;
            this.f18637f = z4;
        }

        public static /* synthetic */ com.google.common.util.concurrent.f d(h hVar, Void r5) {
            return hVar.f18637f ? hVar.f18632a.z().x() : A.n.p(null);
        }

        public static /* synthetic */ Object e(h hVar, androidx.concurrent.futures.c.a aVar) {
            hVar.f18632a.H().b(aVar, true);
            return "TorchOn";
        }

        @Override // n.Z.e
        public com.google.common.util.concurrent.f<Boolean> a(TotalCaptureResult totalCaptureResult) {
            O.a("Camera2CapturePipeline", "TorchTask#preCapture: isFlashRequired = " + Z.e(this.f18633b, totalCaptureResult));
            if (Z.e(this.f18633b, totalCaptureResult)) {
                if (!this.f18632a.Q()) {
                    O.a("Camera2CapturePipeline", "Turn on torch");
                    this.f18634c = true;
                    return A.d.a(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: n.y0
                        @Override // androidx.concurrent.futures.c.InterfaceC0083c
                        public final Object a(c.a aVar) {
                            return Z.h.e(this.f18913a, aVar);
                        }
                    })).f(new A.a() { // from class: n.z0
                        @Override // A.a
                        public final f apply(Object obj) {
                            return Z.h.d(this.f18920a, (Void) obj);
                        }
                    }, this.f18635d).f(new A.a() { // from class: n.A0
                        @Override // A.a
                        public final f apply(Object obj) {
                            Z.h hVar = this.f18304a;
                            return Z.i(Z.h.f18631g, hVar.f18636e, hVar.f18632a, new Z.f.a() { // from class: n.C0
                                @Override // n.Z.f.a
                                public final boolean a(TotalCaptureResult totalCaptureResult2) {
                                    return Z.d(totalCaptureResult2, true);
                                }
                            });
                        }
                    }, this.f18635d).e(new p051k.a() { // from class: n.B0
                        @Override // p051k.a
                        public final Object apply(Object obj) {
                            return Boolean.FALSE;
                        }
                    }, p122z.a.a());
                }
                O.a("Camera2CapturePipeline", "Torch already on, not turn on");
            }
            return A.n.p(Boolean.FALSE);
        }

        @Override // n.Z.e
        public boolean b() {
            return this.f18633b == 0;
        }

        @Override // n.Z.e
        public void c() {
            if (this.f18634c) {
                this.f18632a.H().b(null, false);
                O.a("Camera2CapturePipeline", "Turning off torch");
                if (this.f18637f) {
                    this.f18632a.z().h(false, true);
                }
            }
        }
    }

    Z(C1271t c1271t, k kVar, k0 k0Var, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.f18591a = c1271t;
        Integer num = (Integer) kVar.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.f18597g = num != null && num.intValue() == 2;
        this.f18595e = executor;
        this.f18596f = scheduledExecutorService;
        this.f18594d = k0Var;
        this.f18592b = new B(k0Var);
        this.f18593c = p084r.g.a(new W(kVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d(TotalCaptureResult totalCaptureResult, boolean z4) {
        if (totalCaptureResult == null) {
            return false;
        }
        return H.a(new C1230f(totalCaptureResult), z4);
    }

    static boolean e(int i5, TotalCaptureResult totalCaptureResult) {
        O.a("Camera2CapturePipeline", "isFlashRequired: flashMode = " + i5);
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 == 2) {
                    return false;
                }
                if (i5 != 3) {
                    throw new AssertionError(i5);
                }
            }
            return true;
        }
        Integer num = totalCaptureResult != null ? (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE) : null;
        O.a("Camera2CapturePipeline", "isFlashRequired: aeState = " + num);
        return num != null && num.intValue() == 4;
    }

    private boolean f(int i5) {
        return this.f18592b.a() || this.f18598h == 3 || i5 == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.google.common.util.concurrent.f<TotalCaptureResult> i(long j5, ScheduledExecutorService scheduledExecutorService, C1271t c1271t, f.a aVar) {
        return A.n.r(TimeUnit.NANOSECONDS.toMillis(j5), scheduledExecutorService, null, true, j(c1271t, aVar));
    }

    static com.google.common.util.concurrent.f<TotalCaptureResult> j(final C1271t c1271t, f.a aVar) {
        final f fVar = new f(aVar);
        c1271t.u(fVar);
        com.google.common.util.concurrent.f<TotalCaptureResult> fVarC = fVar.c();
        fVarC.b(new Runnable() { // from class: n.V
            @Override // java.lang.Runnable
            public final void run() {
                c1271t.R(fVar);
            }
        }, c1271t.f18846c);
        return fVarC;
    }

    d b(int i5, int i6, int i7) {
        int i8;
        n nVar = new n(this.f18594d);
        d dVar = new d(this.f18598h, this.f18595e, this.f18596f, this.f18591a, this.f18597g, nVar);
        if (i5 == 0) {
            dVar.f(new b(this.f18591a));
        }
        if (i6 != 3) {
            if (this.f18593c) {
                if (f(i7)) {
                    i8 = i6;
                    dVar.f(new h(this.f18591a, i8, this.f18595e, this.f18596f, (this.f18592b.a() || this.f18591a.N()) ? false : true));
                } else {
                    i8 = i6;
                    dVar.f(new a(this.f18591a, i8, nVar));
                }
            }
            O.a("Camera2CapturePipeline", "createPipeline: captureMode = " + i5 + ", flashMode = " + i8 + ", flashType = " + i7 + ", pipeline tasks = " + dVar.f18617h);
            return dVar;
        }
        dVar.f(new g(this.f18591a, this.f18595e, this.f18596f, new A(this.f18594d)));
        i8 = i6;
        O.a("Camera2CapturePipeline", "createPipeline: captureMode = " + i5 + ", flashMode = " + i8 + ", flashType = " + i7 + ", pipeline tasks = " + dVar.f18617h);
        return dVar;
    }

    InterfaceC1414j c(int i5, int i6, int i7) {
        return new c(b(i5, i6, i7), this.f18595e, i6);
    }

    public void g(int i5) {
        this.f18598h = i5;
    }

    public com.google.common.util.concurrent.f<List<Void>> h(List<i> list, int i5, int i6, int i7) {
        return A.n.s(b(i5, i6, i7).i(list, i6));
    }
}
