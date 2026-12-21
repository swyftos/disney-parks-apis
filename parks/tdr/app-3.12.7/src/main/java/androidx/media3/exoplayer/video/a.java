package androidx.media3.exoplayer.video;

import J0.B;
import J0.C0889h;
import J0.D;
import J0.InterfaceC0892k;
import J0.J;
import J0.K;
import J0.L;
import J0.n;
import J0.r;
import M0.C1466a;
import M0.G;
import M0.InterfaceC1468c;
import M0.x;
import android.content.Context;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.video.a;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p016b1.t;
import p254t5.s;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements t, K.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Executor f20729p = new Executor() { // from class: b1.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            a.d(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f20730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f20731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.exoplayer.video.g f20732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.video.h f20733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final B.a f20734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC1468c f20735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final CopyOnWriteArraySet<d> f20736g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r f20737h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p016b1.h f20738i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private M0.i f20739j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private B f20740k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Pair<Surface, x> f20741l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f20742m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f20743n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f20744o;

    /* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f20745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.media3.exoplayer.video.g f20746b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private J.a f20747c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private B.a f20748d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private InterfaceC1468c f20749e = InterfaceC1468c.f7416a;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f20750f;

        public b(Context context, androidx.media3.exoplayer.video.g gVar) {
            this.f20745a = context.getApplicationContext();
            this.f20746b = gVar;
        }

        public a e() {
            C1466a.g(!this.f20750f);
            if (this.f20748d == null) {
                if (this.f20747c == null) {
                    this.f20747c = new e();
                }
                this.f20748d = new f(this.f20747c);
            }
            a aVar = new a(this);
            this.f20750f = true;
            return aVar;
        }

        public b f(InterfaceC1468c interfaceC1468c) {
            this.f20749e = interfaceC1468c;
            return this;
        }
    }

    /* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
    private final class c implements androidx.media3.exoplayer.video.h.a {
        private c() {
        }

        @Override // androidx.media3.exoplayer.video.h.a
        public void a() {
            Iterator it = a.this.f20736g.iterator();
            while (it.hasNext()) {
                ((d) it.next()).s(a.this);
            }
            ((B) C1466a.i(a.this.f20740k)).d(-2L);
        }

        @Override // androidx.media3.exoplayer.video.h.a
        public void b(long j10, long j11, long j12, boolean z10) {
            if (z10 && a.this.f20741l != null) {
                Iterator it = a.this.f20736g.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).v(a.this);
                }
            }
            if (a.this.f20738i != null) {
                a.this.f20738i.m(j11, a.this.f20735f.b(), a.this.f20737h == null ? new r.b().K() : a.this.f20737h, null);
            }
            ((B) C1466a.i(a.this.f20740k)).d(j10);
        }

        @Override // androidx.media3.exoplayer.video.h.a
        public void c(L l10) {
            a.this.f20737h = new r.b().t0(l10.f3291a).Y(l10.f3292b).o0("video/raw").K();
            Iterator it = a.this.f20736g.iterator();
            while (it.hasNext()) {
                ((d) it.next()).g(a.this, l10);
            }
        }
    }

    /* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
    public interface d {
        void g(a aVar, L l10);

        void s(a aVar);

        void v(a aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
    static final class e implements J.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final p254t5.r<J.a> f20752a = s.a(new p254t5.r() { // from class: androidx.media3.exoplayer.video.b
            @Override // p254t5.r
            public final Object get() {
                return a.e.a();
            }
        });

        private e() {
        }

        public static /* synthetic */ J.a a() {
            try {
                Class<?> cls = Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                return (J.a) C1466a.e(cls.getMethod("build", new Class[0]).invoke(cls.getConstructor(new Class[0]).newInstance(new Object[0]), new Object[0]));
            } catch (Exception e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
    private static final class f implements B.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final J.a f20753a;

        public f(J.a aVar) {
            this.f20753a = aVar;
        }

        @Override // J0.B.a
        public B a(Context context, C0889h c0889h, InterfaceC0892k interfaceC0892k, K.a aVar, Executor executor, List<n> list, long j10) throws VideoFrameProcessingException {
            try {
                return ((B.a) Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(J.a.class).newInstance(this.f20753a)).a(context, c0889h, interfaceC0892k, aVar, executor, list, j10);
            } catch (Exception e10) {
                throw VideoFrameProcessingException.a(e10);
            }
        }
    }

    /* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Constructor<?> f20754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f20755b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Method f20756c;

        public static n a(float f10) {
            try {
                b();
                Object objNewInstance = f20754a.newInstance(new Object[0]);
                f20755b.invoke(objNewInstance, Float.valueOf(f10));
                return (n) C1466a.e(f20756c.invoke(objNewInstance, new Object[0]));
            } catch (Exception e10) {
                throw new IllegalStateException(e10);
            }
        }

        @EnsuresNonNull({"scaleAndRotateTransformationBuilderConstructor", "setRotationMethod", "buildScaleAndRotateTransformationMethod"})
        private static void b() throws NoSuchMethodException, ClassNotFoundException {
            if (f20754a == null || f20755b == null || f20756c == null) {
                Class<?> cls = Class.forName("androidx.media3.effect.ScaleAndRotateTransformation$Builder");
                f20754a = cls.getConstructor(new Class[0]);
                f20755b = cls.getMethod("setRotationDegrees", Float.TYPE);
                f20756c = cls.getMethod("build", new Class[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
    final class h implements VideoSink, d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f20757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f20758b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private n f20760d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private J f20761e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private r f20762f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f20763g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f20764h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f20765i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f20766j;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f20769m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f20770n;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayList<n> f20759c = new ArrayList<>();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f20767k = -9223372036854775807L;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f20768l = -9223372036854775807L;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private VideoSink.a f20771o = VideoSink.a.f20728a;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Executor f20772p = a.f20729p;

        public h(Context context) {
            this.f20757a = context;
            this.f20758b = G.a0(context);
        }

        public static /* synthetic */ void A(h hVar, VideoSink.a aVar, L l10) {
            hVar.getClass();
            aVar.b(hVar, l10);
        }

        private void B() {
            if (this.f20762f == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            n nVar = this.f20760d;
            if (nVar != null) {
                arrayList.add(nVar);
            }
            arrayList.addAll(this.f20759c);
            r rVar = (r) C1466a.e(this.f20762f);
            ((J) C1466a.i(this.f20761e)).c(this.f20763g, arrayList, new J0.s.b(a.z(rVar.f3438A), rVar.f3469t, rVar.f3470u).b(rVar.f3473x).a());
            this.f20767k = -9223372036854775807L;
        }

        private void C(long j10) {
            if (this.f20766j) {
                a.this.F(this.f20765i, j10, this.f20764h);
                this.f20766j = false;
            }
        }

        public static /* synthetic */ void y(h hVar, VideoSink.a aVar) {
            hVar.getClass();
            aVar.c((VideoSink) C1466a.i(hVar));
        }

        public static /* synthetic */ void z(h hVar, VideoSink.a aVar) {
            hVar.getClass();
            aVar.a(hVar);
        }

        public void D(List<n> list) {
            this.f20759c.clear();
            this.f20759c.addAll(list);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void N(float f10) {
            a.this.J(f10);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void a() {
            a.this.G();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public Surface b() {
            C1466a.g(isInitialized());
            return ((J) C1466a.i(this.f20761e)).b();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void c(p016b1.h hVar) {
            a.this.K(hVar);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public boolean d() {
            if (!isInitialized()) {
                return false;
            }
            long j10 = this.f20767k;
            return j10 != -9223372036854775807L && a.this.A(j10);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public boolean e() {
            return isInitialized() && a.this.D();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void f() {
            a.this.f20732c.a();
        }

        @Override // androidx.media3.exoplayer.video.a.d
        public void g(a aVar, final L l10) {
            final VideoSink.a aVar2 = this.f20771o;
            this.f20772p.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.c
                @Override // java.lang.Runnable
                public final void run() {
                    a.h.A(this.f20774a, aVar2, l10);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public long h(long j10, boolean z10) {
            C1466a.g(isInitialized());
            C1466a.g(this.f20758b != -1);
            long j11 = this.f20770n;
            if (j11 != -9223372036854775807L) {
                if (!a.this.A(j11)) {
                    return -9223372036854775807L;
                }
                B();
                this.f20770n = -9223372036854775807L;
            }
            if (((J) C1466a.i(this.f20761e)).e() >= this.f20758b || !((J) C1466a.i(this.f20761e)).d()) {
                return -9223372036854775807L;
            }
            long j12 = j10 - this.f20765i;
            C(j12);
            this.f20768l = j12;
            if (z10) {
                this.f20767k = j12;
            }
            return j10 * 1000;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void i(long j10, long j11) throws VideoSink.VideoSinkException {
            try {
                a.this.H(j10, j11);
            } catch (ExoPlaybackException e10) {
                r rVarK = this.f20762f;
                if (rVarK == null) {
                    rVarK = new r.b().K();
                }
                throw new VideoSink.VideoSinkException(e10, rVarK);
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        @EnsuresNonNullIf(expression = {"videoFrameProcessor"}, result = true)
        public boolean isInitialized() {
            return this.f20761e != null;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void j() {
            a.this.f20732c.l();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void k(List<n> list) {
            if (this.f20759c.equals(list)) {
                return;
            }
            D(list);
            B();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void l(Surface surface, x xVar) {
            a.this.I(surface, xVar);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void m(long j10, long j11) {
            this.f20766j |= (this.f20764h == j10 && this.f20765i == j11) ? false : true;
            this.f20764h = j10;
            this.f20765i = j11;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public boolean n() {
            return G.D0(this.f20757a);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void o(int i10, r rVar) {
            int i11;
            r rVar2;
            C1466a.g(isInitialized());
            if (i10 != 1 && i10 != 2) {
                throw new UnsupportedOperationException("Unsupported input type " + i10);
            }
            a.this.f20732c.p(rVar.f3471v);
            if (i10 != 1 || G.f7399a >= 21 || (i11 = rVar.f3472w) == -1 || i11 == 0) {
                this.f20760d = null;
            } else if (this.f20760d == null || (rVar2 = this.f20762f) == null || rVar2.f3472w != i11) {
                this.f20760d = g.a(i11);
            }
            this.f20763g = i10;
            this.f20762f = rVar;
            if (this.f20769m) {
                C1466a.g(this.f20768l != -9223372036854775807L);
                this.f20770n = this.f20768l;
            } else {
                B();
                this.f20769m = true;
                this.f20770n = -9223372036854775807L;
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void p(boolean z10) {
            a.this.f20732c.h(z10);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void q() {
            a.this.f20732c.k();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void r(r rVar) throws VideoSink.VideoSinkException {
            C1466a.g(!isInitialized());
            this.f20761e = a.this.B(rVar);
        }

        @Override // androidx.media3.exoplayer.video.a.d
        public void s(a aVar) {
            final VideoSink.a aVar2 = this.f20771o;
            this.f20772p.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.d
                @Override // java.lang.Runnable
                public final void run() {
                    a.h.y(this.f20777a, aVar2);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void t() {
            a.this.f20732c.g();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void u() {
            a.this.w();
        }

        @Override // androidx.media3.exoplayer.video.a.d
        public void v(a aVar) {
            final VideoSink.a aVar2 = this.f20771o;
            this.f20772p.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.e
                @Override // java.lang.Runnable
                public final void run() {
                    a.h.z(this.f20779a, aVar2);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void w(boolean z10) {
            if (isInitialized()) {
                this.f20761e.flush();
            }
            this.f20769m = false;
            this.f20767k = -9223372036854775807L;
            this.f20768l = -9223372036854775807L;
            a.this.x();
            if (z10) {
                a.this.f20732c.m();
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void x(VideoSink.a aVar, Executor executor) {
            this.f20771o = aVar;
            this.f20772p = executor;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A(long j10) {
        return this.f20742m == 0 && this.f20733d.d(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public J B(r rVar) throws VideoSink.VideoSinkException {
        C1466a.g(this.f20743n == 0);
        C0889h c0889hZ = z(rVar.f3438A);
        if (c0889hZ.f3367c == 7 && G.f7399a < 34) {
            c0889hZ = c0889hZ.a().e(6).a();
        }
        C0889h c0889h = c0889hZ;
        final M0.i iVarE = this.f20735f.e((Looper) C1466a.i(Looper.myLooper()), null);
        this.f20739j = iVarE;
        try {
            B.a aVar = this.f20734e;
            Context context = this.f20730a;
            InterfaceC0892k interfaceC0892k = InterfaceC0892k.f3378a;
            Objects.requireNonNull(iVarE);
            this.f20740k = aVar.a(context, c0889h, interfaceC0892k, this, new Executor() { // from class: b1.a
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    iVarE.h(runnable);
                }
            }, AbstractC5173t.B(), 0L);
            Pair<Surface, x> pair = this.f20741l;
            if (pair != null) {
                Surface surface = (Surface) pair.first;
                x xVar = (x) pair.second;
                E(surface, xVar.b(), xVar.a());
            }
            this.f20740k.e(0);
            this.f20743n = 1;
            return this.f20740k.c(0);
        } catch (VideoFrameProcessingException e10) {
            throw new VideoSink.VideoSinkException(e10, rVar);
        }
    }

    private boolean C() {
        return this.f20743n == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean D() {
        return this.f20742m == 0 && this.f20733d.e();
    }

    private void E(Surface surface, int i10, int i11) {
        if (this.f20740k != null) {
            this.f20740k.b(surface != null ? new D(surface, i10, i11) : null);
            this.f20732c.q(surface);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(long j10, long j11, long j12) {
        this.f20744o = j10;
        this.f20733d.h(j11, j12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(float f10) {
        this.f20733d.k(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(p016b1.h hVar) {
        this.f20738i = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        if (C()) {
            this.f20742m++;
            this.f20733d.b();
            ((M0.i) C1466a.i(this.f20739j)).h(new Runnable() { // from class: b1.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f22495a.y();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        int i10 = this.f20742m - 1;
        this.f20742m = i10;
        if (i10 > 0) {
            return;
        }
        if (i10 < 0) {
            throw new IllegalStateException(String.valueOf(this.f20742m));
        }
        this.f20733d.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static C0889h z(C0889h c0889h) {
        return (c0889h == null || !c0889h.g()) ? C0889h.f3357h : c0889h;
    }

    public void G() {
        if (this.f20743n == 2) {
            return;
        }
        M0.i iVar = this.f20739j;
        if (iVar != null) {
            iVar.e(null);
        }
        B b10 = this.f20740k;
        if (b10 != null) {
            b10.a();
        }
        this.f20741l = null;
        this.f20743n = 2;
    }

    public void H(long j10, long j11) throws ExoPlaybackException {
        if (this.f20742m == 0) {
            this.f20733d.i(j10, j11);
        }
    }

    public void I(Surface surface, x xVar) {
        Pair<Surface, x> pair = this.f20741l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((x) this.f20741l.second).equals(xVar)) {
            return;
        }
        this.f20741l = Pair.create(surface, xVar);
        E(surface, xVar.b(), xVar.a());
    }

    @Override // p016b1.t
    public androidx.media3.exoplayer.video.g a() {
        return this.f20732c;
    }

    @Override // p016b1.t
    public VideoSink b() {
        return this.f20731b;
    }

    public void v(d dVar) {
        this.f20736g.add(dVar);
    }

    public void w() {
        x xVar = x.f7477c;
        E(null, xVar.b(), xVar.a());
        this.f20741l = null;
    }

    private a(b bVar) {
        Context context = bVar.f20745a;
        this.f20730a = context;
        h hVar = new h(context);
        this.f20731b = hVar;
        InterfaceC1468c interfaceC1468c = bVar.f20749e;
        this.f20735f = interfaceC1468c;
        androidx.media3.exoplayer.video.g gVar = bVar.f20746b;
        this.f20732c = gVar;
        gVar.o(interfaceC1468c);
        this.f20733d = new androidx.media3.exoplayer.video.h(new c(), gVar);
        this.f20734e = (B.a) C1466a.i(bVar.f20748d);
        this.f20736g = new CopyOnWriteArraySet<>();
        this.f20743n = 0;
        v(hVar);
    }

    public static /* synthetic */ void d(Runnable runnable) {
    }
}
