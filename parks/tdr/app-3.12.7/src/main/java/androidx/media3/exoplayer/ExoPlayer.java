package androidx.media3.exoplayer;

import J0.C0884c;
import M0.C1466a;
import M0.InterfaceC1468c;
import R0.C1720o0;
import R0.InterfaceC1691a;
import android.content.Context;
import android.os.Looper;
import androidx.core.app.NotificationManagerCompat;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.exoplayer.C2347f;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.exoplayer.source.C2368i;
import p042d1.C3277l;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface ExoPlayer extends J0.A {

    public static final class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        long f19430A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        long f19431B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        boolean f19432C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        boolean f19433D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        Looper f19434E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        boolean f19435F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        boolean f19436G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        String f19437H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        boolean f19438I;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f19439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        InterfaceC1468c f19440b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f19441c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        p254t5.r<Q0.q> f19442d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        p254t5.r<androidx.media3.exoplayer.source.r.a> f19443e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        p254t5.r<Z0.C> f19444f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        p254t5.r<S> f19445g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        p254t5.r<p002a1.d> f19446h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        p254t5.g<InterfaceC1468c, InterfaceC1691a> f19447i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Looper f19448j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f19449k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        PriorityTaskManager f19450l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        C0884c f19451m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f19452n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f19453o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f19454p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f19455q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f19456r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f19457s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f19458t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f19459u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Q0.r f19460v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        long f19461w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        long f19462x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        long f19463y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        Q0.n f19464z;

        public b(final Context context) {
            this(context, new p254t5.r() { // from class: Q0.e
                @Override // p254t5.r
                public final Object get() {
                    return ExoPlayer.b.a(context);
                }
            }, new p254t5.r() { // from class: Q0.f
                @Override // p254t5.r
                public final Object get() {
                    return ExoPlayer.b.b(context);
                }
            });
        }

        public static /* synthetic */ Q0.q a(Context context) {
            return new Q0.d(context);
        }

        public static /* synthetic */ androidx.media3.exoplayer.source.r.a b(Context context) {
            return new C2368i(context, new C3277l());
        }

        public static /* synthetic */ Z0.C d(Context context) {
            return new Z0.n(context);
        }

        public ExoPlayer e() {
            C1466a.g(!this.f19435F);
            this.f19435F = true;
            return new E(this, null);
        }

        public b f(C0884c c0884c, boolean z10) {
            C1466a.g(!this.f19435F);
            this.f19451m = (C0884c) C1466a.e(c0884c);
            this.f19452n = z10;
            return this;
        }

        private b(final Context context, p254t5.r<Q0.q> rVar, p254t5.r<androidx.media3.exoplayer.source.r.a> rVar2) {
            this(context, rVar, rVar2, new p254t5.r() { // from class: Q0.g
                @Override // p254t5.r
                public final Object get() {
                    return ExoPlayer.b.d(context);
                }
            }, new p254t5.r() { // from class: Q0.h
                @Override // p254t5.r
                public final Object get() {
                    return new C2347f();
                }
            }, new p254t5.r() { // from class: Q0.i
                @Override // p254t5.r
                public final Object get() {
                    return p002a1.h.l(context);
                }
            }, new p254t5.g() { // from class: Q0.j
                @Override // p254t5.g
                public final Object apply(Object obj) {
                    return new C1720o0((InterfaceC1468c) obj);
                }
            });
        }

        private b(Context context, p254t5.r<Q0.q> rVar, p254t5.r<androidx.media3.exoplayer.source.r.a> rVar2, p254t5.r<Z0.C> rVar3, p254t5.r<S> rVar4, p254t5.r<p002a1.d> rVar5, p254t5.g<InterfaceC1468c, InterfaceC1691a> gVar) {
            this.f19439a = (Context) C1466a.e(context);
            this.f19442d = rVar;
            this.f19443e = rVar2;
            this.f19444f = rVar3;
            this.f19445g = rVar4;
            this.f19446h = rVar5;
            this.f19447i = gVar;
            this.f19448j = M0.G.R();
            this.f19451m = C0884c.f3331g;
            this.f19453o = 0;
            this.f19457s = 1;
            this.f19458t = 0;
            this.f19459u = true;
            this.f19460v = Q0.r.f10035g;
            this.f19461w = 5000L;
            this.f19462x = 15000L;
            this.f19463y = 3000L;
            this.f19464z = new C2346e.b().a();
            this.f19440b = InterfaceC1468c.f7416a;
            this.f19430A = 500L;
            this.f19431B = 2000L;
            this.f19433D = true;
            this.f19437H = "";
            this.f19449k = NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f19465b = new c(-9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f19466a;

        public c(long j10) {
            this.f19466a = j10;
        }
    }

    void a();

    @Override // 
    ExoPlaybackException o();

    void setImageOutput(ImageOutput imageOutput);

    public interface a {
        default void C(boolean z10) {
        }

        default void F(boolean z10) {
        }
    }
}
