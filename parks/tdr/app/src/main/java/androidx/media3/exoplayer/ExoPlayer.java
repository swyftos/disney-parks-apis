package androidx.media3.exoplayer;

import K0.C0396c;
import N0.C0574a;
import N0.InterfaceC0576c;
import S0.C0619o0;
import S0.InterfaceC0590a;
import android.content.Context;
import android.os.Looper;
import androidx.core.app.NotificationManagerCompat;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.exoplayer.C0874f;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.exoplayer.source.C0895i;
import p023e1.C1157l;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface ExoPlayer extends K0.A {

    public static final class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        long f10078A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        long f10079B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        boolean f10080C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        boolean f10081D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        Looper f10082E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        boolean f10083F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        boolean f10084G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        String f10085H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        boolean f10086I;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f10087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        InterfaceC0576c f10088b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f10089c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        u5.r<R0.q> f10090d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        u5.r<androidx.media3.exoplayer.source.r.a> f10091e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        u5.r<p002a1.C> f10092f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        u5.r<S> f10093g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        u5.r<p008b1.d> f10094h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        u5.g<InterfaceC0576c, InterfaceC0590a> f10095i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Looper f10096j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f10097k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        PriorityTaskManager f10098l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        C0396c f10099m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f10100n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10101o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f10102p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f10103q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f10104r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f10105s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f10106t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f10107u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        R0.r f10108v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        long f10109w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        long f10110x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        long f10111y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        R0.n f10112z;

        public b(final Context context) {
            this(context, new u5.r() { // from class: R0.e
                public final Object get() {
                    return ExoPlayer.b.a(context);
                }
            }, new u5.r() { // from class: R0.f
                public final Object get() {
                    return ExoPlayer.b.b(context);
                }
            });
        }

        public static /* synthetic */ R0.q a(Context context) {
            return new R0.d(context);
        }

        public static /* synthetic */ androidx.media3.exoplayer.source.r.a b(Context context) {
            return new C0895i(context, new C1157l());
        }

        public static /* synthetic */ p002a1.C d(Context context) {
            return new p002a1.n(context);
        }

        public ExoPlayer e() {
            C0574a.g(!this.f10083F);
            this.f10083F = true;
            return new E(this, null);
        }

        public b f(C0396c c0396c, boolean z4) {
            C0574a.g(!this.f10083F);
            this.f10099m = (C0396c) C0574a.e(c0396c);
            this.f10100n = z4;
            return this;
        }

        private b(final Context context, u5.r<R0.q> rVar, u5.r<androidx.media3.exoplayer.source.r.a> rVar2) {
            this(context, rVar, rVar2, new u5.r() { // from class: R0.g
                public final Object get() {
                    return ExoPlayer.b.d(context);
                }
            }, new u5.r() { // from class: R0.h
                public final Object get() {
                    return new C0874f();
                }
            }, new u5.r() { // from class: R0.i
                public final Object get() {
                    return p008b1.h.l(context);
                }
            }, new u5.g() { // from class: R0.j
                public final Object apply(Object obj) {
                    return new C0619o0((InterfaceC0576c) obj);
                }
            });
        }

        private b(Context context, u5.r<R0.q> rVar, u5.r<androidx.media3.exoplayer.source.r.a> rVar2, u5.r<p002a1.C> rVar3, u5.r<S> rVar4, u5.r<p008b1.d> rVar5, u5.g<InterfaceC0576c, InterfaceC0590a> gVar) {
            this.f10087a = (Context) C0574a.e(context);
            this.f10090d = rVar;
            this.f10091e = rVar2;
            this.f10092f = rVar3;
            this.f10093g = rVar4;
            this.f10094h = rVar5;
            this.f10095i = gVar;
            this.f10096j = N0.G.R();
            this.f10099m = C0396c.f1776g;
            this.f10101o = 0;
            this.f10105s = 1;
            this.f10106t = 0;
            this.f10107u = true;
            this.f10108v = R0.r.f3822g;
            this.f10109w = 5000L;
            this.f10110x = 15000L;
            this.f10111y = 3000L;
            this.f10112z = new C0873e.b().a();
            this.f10088b = InterfaceC0576c.f3069a;
            this.f10078A = 500L;
            this.f10079B = 2000L;
            this.f10081D = true;
            this.f10085H = "";
            this.f10097k = NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f10113b = new c(-9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f10114a;

        public c(long j5) {
            this.f10114a = j5;
        }
    }

    void a();

    @Override // 
    ExoPlaybackException n();

    void setImageOutput(ImageOutput imageOutput);

    public interface a {
        default void C(boolean z4) {
        }

        default void F(boolean z4) {
        }
    }
}
