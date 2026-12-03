package androidx.media3.exoplayer.video;

import K0.B;
import K0.C0401h;
import K0.D;
import K0.InterfaceC0404k;
import K0.J;
import K0.K;
import K0.L;
import K0.n;
import K0.r;
import N0.C0574a;
import N0.G;
import N0.InterfaceC0576c;
import N0.x;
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
import p013c1.t;
import u5.s;

/* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements t, K.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Executor f11377p = new Executor() { // from class: c1.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            a.d(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f11378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f11379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.exoplayer.video.g f11380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.video.h f11381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final B.a f11382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC0576c f11383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final CopyOnWriteArraySet<d> f11384g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r f11385h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p013c1.h f11386i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private N0.i f11387j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private B f11388k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Pair<Surface, x> f11389l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f11390m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f11391n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f11392o;

    /* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f11393a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.media3.exoplayer.video.g f11394b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private J.a f11395c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private B.a f11396d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private InterfaceC0576c f11397e = InterfaceC0576c.f3069a;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f11398f;

        public b(Context context, androidx.media3.exoplayer.video.g gVar) {
            this.f11393a = context.getApplicationContext();
            this.f11394b = gVar;
        }

        public a e() {
            C0574a.g(!this.f11398f);
            if (this.f11396d == null) {
                if (this.f11395c == null) {
                    this.f11395c = new e();
                }
                this.f11396d = new f(this.f11395c);
            }
            a aVar = new a(this);
            this.f11398f = true;
            return aVar;
        }

        public b f(InterfaceC0576c interfaceC0576c) {
            this.f11397e = interfaceC0576c;
            return this;
        }
    }

    /* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
    private final class c implements androidx.media3.exoplayer.video.h.a {
        private c() {
        }

        @Override // androidx.media3.exoplayer.video.h.a
        public void a() {
            Iterator it = a.this.f11384g.iterator();
            while (it.hasNext()) {
                ((d) it.next()).s(a.this);
            }
            ((B) C0574a.i(a.this.f11388k)).d(-2L);
        }

        @Override // androidx.media3.exoplayer.video.h.a
        public void b(long j5, long j6, long j7, boolean z4) {
            if (z4 && a.this.f11389l != null) {
                Iterator it = a.this.f11384g.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).v(a.this);
                }
            }
            if (a.this.f11386i != null) {
                a.this.f11386i.b(j6, a.this.f11383f.b(), a.this.f11385h == null ? new r.b().K() : a.this.f11385h, null);
            }
            ((B) C0574a.i(a.this.f11388k)).d(j5);
        }

        @Override // androidx.media3.exoplayer.video.h.a
        public void f(L l5) {
            a.this.f11385h = new r.b().t0(l5.f1736a).Y(l5.f1737b).o0("video/raw").K();
            Iterator it = a.this.f11384g.iterator();
            while (it.hasNext()) {
                ((d) it.next()).r(a.this, l5);
            }
        }
    }

    /* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
    public interface d {
        void r(a aVar, L l5);

        void s(a aVar);

        void v(a aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
    static final class e implements J.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final u5.r<J.a> f11400a = s.a(new u5.r() { // from class: androidx.media3.exoplayer.video.b
            public final Object get() {
                return a.e.a();
            }
        });

        private e() {
        }

        public static /* synthetic */ J.a a() {
            try {
                Class<?> cls = Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                return (J.a) C0574a.e(cls.getMethod("build", new Class[0]).invoke(cls.getConstructor(new Class[0]).newInstance(new Object[0]), new Object[0]));
            } catch (Exception e5) {
                throw new IllegalStateException(e5);
            }
        }
    }

    /* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
    private static final class f implements B.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final J.a f11401a;

        public f(J.a aVar) {
            this.f11401a = aVar;
        }

        @Override // K0.B.a
        public B a(Context context, C0401h c0401h, InterfaceC0404k interfaceC0404k, K.a aVar, Executor executor, List<n> list, long j5) throws VideoFrameProcessingException {
            try {
                return ((B.a) Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(J.a.class).newInstance(this.f11401a)).a(context, c0401h, interfaceC0404k, aVar, executor, list, j5);
            } catch (Exception e5) {
                throw VideoFrameProcessingException.a(e5);
            }
        }
    }

    /* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Constructor<?> f11402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f11403b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Method f11404c;

        public static n a(float f5) {
            try {
                b();
                Object objNewInstance = f11402a.newInstance(new Object[0]);
                f11403b.invoke(objNewInstance, Float.valueOf(f5));
                return (n) C0574a.e(f11404c.invoke(objNewInstance, new Object[0]));
            } catch (Exception e5) {
                throw new IllegalStateException(e5);
            }
        }

        @EnsuresNonNull({"scaleAndRotateTransformationBuilderConstructor", "setRotationMethod", "buildScaleAndRotateTransformationMethod"})
        private static void b() throws NoSuchMethodException, ClassNotFoundException {
            if (f11402a == null || f11403b == null || f11404c == null) {
                Class<?> cls = Class.forName("androidx.media3.effect.ScaleAndRotateTransformation$Builder");
                f11402a = cls.getConstructor(new Class[0]);
                f11403b = cls.getMethod("setRotationDegrees", Float.TYPE);
                f11404c = cls.getMethod("build", new Class[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
    final class h implements VideoSink, d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f11405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f11406b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private n f11408d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private J f11409e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private r f11410f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f11411g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f11412h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f11413i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f11414j;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f11417m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f11418n;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayList<n> f11407c = new ArrayList<>();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f11415k = -9223372036854775807L;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f11416l = -9223372036854775807L;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private VideoSink.a f11419o = VideoSink.a.f11376a;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Executor f11420p = a.f11377p;

        public h(Context context) {
            this.f11405a = context;
            this.f11406b = G.a0(context);
        }

        public static /* synthetic */ void A(h hVar, VideoSink.a aVar, L l5) {
            hVar.getClass();
            aVar.b(hVar, l5);
        }

        private void B() {
            if (this.f11410f == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            n nVar = this.f11408d;
            if (nVar != null) {
                arrayList.add(nVar);
            }
            arrayList.addAll(this.f11407c);
            r rVar = (r) C0574a.e(this.f11410f);
            ((J) C0574a.i(this.f11409e)).c(this.f11411g, arrayList, new K0.s.b(a.z(rVar.f1883A), rVar.f1914t, rVar.f1915u).b(rVar.f1918x).a());
            this.f11415k = -9223372036854775807L;
        }

        private void C(long j5) {
            if (this.f11414j) {
                a.this.F(this.f11413i, j5, this.f11412h);
                this.f11414j = false;
            }
        }

        public static /* synthetic */ void y(h hVar, VideoSink.a aVar) {
            hVar.getClass();
            aVar.c((VideoSink) C0574a.i(hVar));
        }

        public static /* synthetic */ void z(h hVar, VideoSink.a aVar) {
            hVar.getClass();
            aVar.a(hVar);
        }

        public void D(List<n> list) {
            this.f11407c.clear();
            this.f11407c.addAll(list);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void N(float f5) {
            a.this.J(f5);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void a() {
            a.this.G();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public Surface b() {
            C0574a.g(isInitialized());
            return ((J) C0574a.i(this.f11409e)).b();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void c(Surface surface, x xVar) {
            a.this.I(surface, xVar);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public boolean d() {
            if (!isInitialized()) {
                return false;
            }
            long j5 = this.f11415k;
            return j5 != -9223372036854775807L && a.this.A(j5);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public boolean e() {
            return isInitialized() && a.this.D();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void f() {
            a.this.f11380c.a();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public long g(long j5, boolean z4) {
            C0574a.g(isInitialized());
            C0574a.g(this.f11406b != -1);
            long j6 = this.f11418n;
            if (j6 != -9223372036854775807L) {
                if (!a.this.A(j6)) {
                    return -9223372036854775807L;
                }
                B();
                this.f11418n = -9223372036854775807L;
            }
            if (((J) C0574a.i(this.f11409e)).e() >= this.f11406b || !((J) C0574a.i(this.f11409e)).d()) {
                return -9223372036854775807L;
            }
            long j7 = j5 - this.f11413i;
            C(j7);
            this.f11416l = j7;
            if (z4) {
                this.f11415k = j7;
            }
            return j5 * 1000;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void h() {
            a.this.f11380c.l();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void i(long j5, long j6) throws VideoSink.VideoSinkException {
            try {
                a.this.H(j5, j6);
            } catch (ExoPlaybackException e5) {
                r rVarK = this.f11410f;
                if (rVarK == null) {
                    rVarK = new r.b().K();
                }
                throw new VideoSink.VideoSinkException(e5, rVarK);
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        @EnsuresNonNullIf(expression = {"videoFrameProcessor"}, result = true)
        public boolean isInitialized() {
            return this.f11409e != null;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void j(List<n> list) {
            if (this.f11407c.equals(list)) {
                return;
            }
            D(list);
            B();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void k(long j5, long j6) {
            this.f11414j |= (this.f11412h == j5 && this.f11413i == j6) ? false : true;
            this.f11412h = j5;
            this.f11413i = j6;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public boolean l() {
            return G.D0(this.f11405a);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void m(int i5, r rVar) {
            int i6;
            r rVar2;
            C0574a.g(isInitialized());
            if (i5 != 1 && i5 != 2) {
                throw new UnsupportedOperationException("Unsupported input type " + i5);
            }
            a.this.f11380c.p(rVar.f1916v);
            if (i5 != 1 || G.f3052a >= 21 || (i6 = rVar.f1917w) == -1 || i6 == 0) {
                this.f11408d = null;
            } else if (this.f11408d == null || (rVar2 = this.f11410f) == null || rVar2.f1917w != i6) {
                this.f11408d = g.a(i6);
            }
            this.f11411g = i5;
            this.f11410f = rVar;
            if (this.f11417m) {
                C0574a.g(this.f11416l != -9223372036854775807L);
                this.f11418n = this.f11416l;
            } else {
                B();
                this.f11417m = true;
                this.f11418n = -9223372036854775807L;
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void n(p013c1.h hVar) {
            a.this.K(hVar);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void o(boolean z4) {
            a.this.f11380c.h(z4);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void p(r rVar) throws VideoSink.VideoSinkException {
            C0574a.g(!isInitialized());
            this.f11409e = a.this.B(rVar);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void q() {
            a.this.f11380c.k();
        }

        @Override // androidx.media3.exoplayer.video.a.d
        public void r(a aVar, final L l5) {
            final VideoSink.a aVar2 = this.f11419o;
            this.f11420p.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.c
                @Override // java.lang.Runnable
                public final void run() {
                    a.h.A(this.f11422a, aVar2, l5);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.a.d
        public void s(a aVar) {
            final VideoSink.a aVar2 = this.f11419o;
            this.f11420p.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.d
                @Override // java.lang.Runnable
                public final void run() {
                    a.h.y(this.f11425a, aVar2);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void t() {
            a.this.f11380c.g();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void u() {
            a.this.w();
        }

        @Override // androidx.media3.exoplayer.video.a.d
        public void v(a aVar) {
            final VideoSink.a aVar2 = this.f11419o;
            this.f11420p.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.e
                @Override // java.lang.Runnable
                public final void run() {
                    a.h.z(this.f11427a, aVar2);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void w(boolean z4) {
            if (isInitialized()) {
                this.f11409e.flush();
            }
            this.f11417m = false;
            this.f11415k = -9223372036854775807L;
            this.f11416l = -9223372036854775807L;
            a.this.x();
            if (z4) {
                a.this.f11380c.m();
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void x(VideoSink.a aVar, Executor executor) {
            this.f11419o = aVar;
            this.f11420p = executor;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A(long j5) {
        return this.f11390m == 0 && this.f11381d.d(j5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public J B(r rVar) throws VideoSink.VideoSinkException {
        C0574a.g(this.f11391n == 0);
        C0401h c0401hZ = z(rVar.f1883A);
        if (c0401hZ.f1812c == 7 && G.f3052a < 34) {
            c0401hZ = c0401hZ.a().e(6).a();
        }
        C0401h c0401h = c0401hZ;
        final N0.i iVarE = this.f11383f.e((Looper) C0574a.i(Looper.myLooper()), null);
        this.f11387j = iVarE;
        try {
            B.a aVar = this.f11382e;
            Context context = this.f11378a;
            InterfaceC0404k interfaceC0404k = InterfaceC0404k.f1823a;
            Objects.requireNonNull(iVarE);
            this.f11388k = aVar.a(context, c0401h, interfaceC0404k, this, new Executor() { // from class: c1.a
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    iVarE.h(runnable);
                }
            }, v5.t.z(), 0L);
            Pair<Surface, x> pair = this.f11389l;
            if (pair != null) {
                Surface surface = (Surface) pair.first;
                x xVar = (x) pair.second;
                E(surface, xVar.b(), xVar.a());
            }
            this.f11388k.e(0);
            this.f11391n = 1;
            return this.f11388k.c(0);
        } catch (VideoFrameProcessingException e5) {
            throw new VideoSink.VideoSinkException(e5, rVar);
        }
    }

    private boolean C() {
        return this.f11391n == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean D() {
        return this.f11390m == 0 && this.f11381d.e();
    }

    private void E(Surface surface, int i5, int i6) {
        if (this.f11388k != null) {
            this.f11388k.b(surface != null ? new D(surface, i5, i6) : null);
            this.f11380c.q(surface);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(long j5, long j6, long j7) {
        this.f11392o = j5;
        this.f11381d.h(j6, j7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(float f5) {
        this.f11381d.k(f5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(p013c1.h hVar) {
        this.f11386i = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        if (C()) {
            this.f11390m++;
            this.f11381d.b();
            ((N0.i) C0574a.i(this.f11387j)).h(new Runnable() { // from class: c1.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f13612a.y();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        int i5 = this.f11390m - 1;
        this.f11390m = i5;
        if (i5 > 0) {
            return;
        }
        if (i5 < 0) {
            throw new IllegalStateException(String.valueOf(this.f11390m));
        }
        this.f11381d.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static C0401h z(C0401h c0401h) {
        return (c0401h == null || !c0401h.g()) ? C0401h.f1802h : c0401h;
    }

    public void G() {
        if (this.f11391n == 2) {
            return;
        }
        N0.i iVar = this.f11387j;
        if (iVar != null) {
            iVar.d(null);
        }
        B b5 = this.f11388k;
        if (b5 != null) {
            b5.a();
        }
        this.f11389l = null;
        this.f11391n = 2;
    }

    public void H(long j5, long j6) throws ExoPlaybackException {
        if (this.f11390m == 0) {
            this.f11381d.i(j5, j6);
        }
    }

    public void I(Surface surface, x xVar) {
        Pair<Surface, x> pair = this.f11389l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((x) this.f11389l.second).equals(xVar)) {
            return;
        }
        this.f11389l = Pair.create(surface, xVar);
        E(surface, xVar.b(), xVar.a());
    }

    @Override // p013c1.t
    public androidx.media3.exoplayer.video.g a() {
        return this.f11380c;
    }

    @Override // p013c1.t
    public VideoSink b() {
        return this.f11379b;
    }

    public void v(d dVar) {
        this.f11384g.add(dVar);
    }

    public void w() {
        x xVar = x.f3130c;
        E(null, xVar.b(), xVar.a());
        this.f11389l = null;
    }

    private a(b bVar) {
        Context context = bVar.f11393a;
        this.f11378a = context;
        h hVar = new h(context);
        this.f11379b = hVar;
        InterfaceC0576c interfaceC0576c = bVar.f11397e;
        this.f11383f = interfaceC0576c;
        androidx.media3.exoplayer.video.g gVar = bVar.f11394b;
        this.f11380c = gVar;
        gVar.o(interfaceC0576c);
        this.f11381d = new androidx.media3.exoplayer.video.h(new c(), gVar);
        this.f11382e = (B.a) C0574a.i(bVar.f11396d);
        this.f11384g = new CopyOnWriteArraySet<>();
        this.f11391n = 0;
        v(hVar);
    }

    public static /* synthetic */ void d(Runnable runnable) {
    }
}
