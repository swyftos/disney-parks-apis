package V3;

import android.content.Context;
import com.disney.id.android.C1119d;
import com.disney.id.android.C1122g;
import com.disney.id.android.C1136p;
import com.disney.id.android.C1138s;
import com.disney.id.android.C1139t;
import com.disney.id.android.C1144y;
import com.disney.id.android.C1145z;
import com.disney.id.android.InterfaceC1117b;
import com.disney.id.android.InterfaceC1121f;
import com.disney.id.android.InterfaceC1123h;
import com.disney.id.android.InterfaceC1126k;
import com.disney.id.android.InterfaceC1127l;
import com.disney.id.android.InterfaceC1133m;
import com.disney.id.android.InterfaceC1134n;
import com.disney.id.android.J;
import com.disney.id.android.K;
import com.disney.id.android.M;
import com.disney.id.android.N;
import com.disney.id.android.O;
import com.disney.id.android.OneIDSession;
import com.disney.id.android.OptionalConfigs;
import com.disney.id.android.PeriodicSCALPBundlerWorker;
import com.disney.id.android.S;
import com.disney.id.android.T;
import com.disney.id.android.U;
import com.disney.id.android.V;
import com.disney.id.android.W;
import com.disney.id.android.X;
import com.disney.id.android.Y;
import com.disney.id.android.Z;
import com.disney.id.android.a0;
import com.disney.id.android.b0;
import com.disney.id.android.c0;
import com.disney.id.android.lightbox.C1130c;
import com.disney.id.android.lightbox.C1131d;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.lightbox.LightboxConfig;
import com.disney.id.android.lightbox.WebToNativeBridgeBase;
import com.disney.id.android.lightbox.WebViewBridgeV4;
import com.disney.id.android.services.BundlerService;
import com.disney.id.android.services.GCService;
import com.disney.id.android.services.LogGoService;

/* JADX INFO: renamed from: V3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DaggerOneIDComponent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0714a {

    /* JADX INFO: renamed from: V3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DaggerOneIDComponent.java */
    public static final class C0055a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private C0718e f4625a;

        public InterfaceC0716c a() {
            if (this.f4625a == null) {
                this.f4625a = new C0718e();
            }
            return new b(this.f4625a);
        }

        public C0055a b(C0718e c0718e) {
            this.f4625a = (C0718e) f7.g.b(c0718e);
            return this;
        }

        private C0055a() {
        }
    }

    /* JADX INFO: renamed from: V3.a$b */
    /* JADX INFO: compiled from: DaggerOneIDComponent.java */
    private static final class b implements InterfaceC0716c {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private o7.b<qb.v> f4626A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private o7.b<LogGoService> f4627B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private o7.b<InterfaceC1117b> f4628C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private o7.b<qb.z> f4629D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private o7.b<BundlerService> f4630E;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C0718e f4631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f4632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private o7.b<Context> f4633c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private o7.b<Y3.a> f4634d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private o7.b<InterfaceC1123h> f4635e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private o7.b<InterfaceC1121f> f4636f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private o7.b<Z> f4637g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private o7.b<InterfaceC1126k> f4638h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private o7.b<InterfaceC1134n> f4639i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private o7.b<b4.n> f4640j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private o7.b<c0> f4641k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private o7.b<Y> f4642l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private o7.b<com.disney.id.android.lightbox.r> f4643m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private o7.b<Xa.a> f4644n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private o7.b<qb.z> f4645o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private o7.b<String> f4646p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private o7.b<GCService> f4647q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private o7.b<X3.d> f4648r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private o7.b<X3.c> f4649s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private o7.b<InterfaceC1133m> f4650t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private o7.b<InterfaceC1127l> f4651u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private o7.b<W> f4652v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private o7.b<V> f4653w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private o7.b<b4.d> f4654x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private o7.b<X> f4655y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private o7.b<qb.z> f4656z;

        private void I(C0718e c0718e) {
            this.f4633c = f7.c.d(l.a(c0718e));
            this.f4634d = f7.c.d(x.a(c0718e));
            this.f4635e = f7.c.d(k.a(c0718e));
            this.f4636f = f7.c.d(j.a(c0718e));
            this.f4637g = f7.c.d(F.a(c0718e));
            this.f4638h = f7.c.d(q.a(c0718e));
            this.f4639i = f7.c.d(y.a(c0718e));
            this.f4640j = f7.c.d(I.a(c0718e, this.f4633c));
            this.f4641k = f7.c.d(H.a(c0718e));
            this.f4642l = f7.c.d(E.a(c0718e));
            this.f4643m = f7.c.d(A.a(c0718e, this.f4633c));
            this.f4644n = f7.c.d(C0720g.a(c0718e));
            this.f4645o = f7.c.d(n.a(c0718e, this.f4633c));
            p pVarA = p.a(c0718e, this.f4636f);
            this.f4646p = pVarA;
            this.f4647q = f7.c.d(o.a(c0718e, this.f4645o, this.f4636f, pVarA, this.f4634d));
            this.f4648r = f7.c.d(t.a(c0718e, this.f4633c));
            this.f4649s = f7.c.d(z.a(c0718e, this.f4633c));
            this.f4650t = f7.c.d(s.a(c0718e));
            this.f4651u = f7.c.d(r.a(c0718e));
            this.f4652v = f7.c.d(C.a(c0718e));
            this.f4653w = f7.c.d(B.a(c0718e));
            this.f4654x = f7.c.d(m.a(c0718e, this.f4633c, this.f4636f));
            this.f4655y = f7.c.d(D.a(c0718e));
            this.f4656z = f7.c.d(u.a(c0718e, this.f4633c));
            w wVarA = w.a(c0718e, this.f4636f);
            this.f4626A = wVarA;
            this.f4627B = f7.c.d(v.a(c0718e, this.f4656z, wVarA));
            this.f4628C = f7.c.d(C0719f.a(c0718e));
            o7.b<qb.z> bVarD = f7.c.d(C0721h.a(c0718e, this.f4633c, this.f4649s));
            this.f4629D = bVarD;
            this.f4630E = f7.c.d(C0722i.a(c0718e, bVarD));
        }

        private a4.a J(a4.a aVar) {
            a4.b.b(aVar, (Y3.a) this.f4634d.get());
            a4.b.a(aVar, (InterfaceC1126k) this.f4638h.get());
            a4.b.c(aVar, (V) this.f4653w.get());
            return aVar;
        }

        private U3.b K(U3.b bVar) {
            U3.c.a(bVar, (Y3.a) this.f4634d.get());
            return bVar;
        }

        private C1130c L(C1130c c1130c) {
            C1131d.a(c1130c, (Y3.a) this.f4634d.get());
            C1131d.b(c1130c, (Y) this.f4642l.get());
            return c1130c;
        }

        private b4.a M(b4.a aVar) {
            b4.b.a(aVar, (Y3.a) this.f4634d.get());
            return aVar;
        }

        private C1119d N(C1119d c1119d) {
            C1122g.a(c1119d, (Y3.a) this.f4634d.get());
            return c1119d;
        }

        private X3.a O(X3.a aVar) {
            X3.b.a(aVar, (Y3.a) this.f4634d.get());
            return aVar;
        }

        private a4.g P(a4.g gVar) {
            a4.h.b(gVar, (b4.n) this.f4640j.get());
            a4.h.a(gVar, f7.c.b(this.f4641k));
            return gVar;
        }

        private LightboxActivity Q(LightboxActivity lightboxActivity) {
            com.disney.id.android.lightbox.i.a(lightboxActivity, (Y3.a) this.f4634d.get());
            com.disney.id.android.lightbox.i.b(lightboxActivity, (Z) this.f4637g.get());
            com.disney.id.android.lightbox.i.c(lightboxActivity, (b4.n) this.f4640j.get());
            com.disney.id.android.lightbox.i.d(lightboxActivity, (com.disney.id.android.lightbox.r) this.f4643m.get());
            return lightboxActivity;
        }

        private LightboxConfig R(LightboxConfig lightboxConfig) {
            com.disney.id.android.lightbox.j.d(lightboxConfig, (X3.c) this.f4649s.get());
            com.disney.id.android.lightbox.j.c(lightboxConfig, (Y3.a) this.f4634d.get());
            com.disney.id.android.lightbox.j.b(lightboxConfig, (InterfaceC1126k) this.f4638h.get());
            com.disney.id.android.lightbox.j.a(lightboxConfig, (InterfaceC1117b) this.f4628C.get());
            return lightboxConfig;
        }

        private b4.e S(b4.e eVar) {
            b4.f.b(eVar, (Y3.a) this.f4634d.get());
            b4.f.a(eVar, (LogGoService) this.f4627B.get());
            return eVar;
        }

        private C1136p T(C1136p c1136p) {
            S.c(c1136p, (InterfaceC1123h) this.f4635e.get());
            S.b(c1136p, (InterfaceC1121f) this.f4636f.get());
            S.h(c1136p, (Y3.a) this.f4634d.get());
            S.p(c1136p, (Z) this.f4637g.get());
            S.e(c1136p, (InterfaceC1126k) this.f4638h.get());
            S.i(c1136p, (InterfaceC1134n) this.f4639i.get());
            S.q(c1136p, (b4.n) this.f4640j.get());
            S.n(c1136p, (c0) this.f4641k.get());
            S.m(c1136p, (Y) this.f4642l.get());
            S.j(c1136p, (com.disney.id.android.lightbox.r) this.f4643m.get());
            S.a(c1136p, (Xa.a) this.f4644n.get());
            S.d(c1136p, (GCService) this.f4647q.get());
            S.o(c1136p, (X3.d) this.f4648r.get());
            S.k(c1136p, (X3.c) this.f4649s.get());
            S.g(c1136p, (InterfaceC1133m) this.f4650t.get());
            S.f(c1136p, (InterfaceC1127l) this.f4651u.get());
            S.l(c1136p, (W) this.f4652v.get());
            return c1136p;
        }

        private C1138s U(C1138s c1138s) {
            C1139t.c(c1138s, (X3.d) this.f4648r.get());
            C1139t.a(c1138s, (Y3.a) this.f4634d.get());
            C1139t.b(c1138s, (Y) this.f4642l.get());
            C1139t.e(c1138s, (b4.n) this.f4640j.get());
            C1139t.d(c1138s, (Z) this.f4637g.get());
            return c1138s;
        }

        private Xa.c V(Xa.c cVar) {
            Xa.d.e(cVar, (Y3.a) this.f4634d.get());
            Xa.d.c(cVar, (InterfaceC1121f) this.f4636f.get());
            Xa.d.f(cVar, (Z) this.f4637g.get());
            Xa.d.g(cVar, (b4.n) this.f4640j.get());
            Xa.d.b(cVar, (BundlerService) this.f4630E.get());
            Xa.d.d(cVar, (InterfaceC1126k) this.f4638h.get());
            Xa.d.a(cVar, (Context) this.f4633c.get());
            return cVar;
        }

        private C1144y W(C1144y c1144y) {
            C1145z.a(c1144y, (Context) this.f4633c.get());
            C1145z.b(c1144y, (Y3.a) this.f4634d.get());
            return c1144y;
        }

        private b4.h X(b4.h hVar) {
            b4.i.b(hVar, (Y3.a) this.f4634d.get());
            b4.i.c(hVar, G.a(this.f4631a));
            b4.i.a(hVar, (InterfaceC1123h) this.f4635e.get());
            return hVar;
        }

        private X3.f Y(X3.f fVar) {
            X3.g.a(fVar, (Y3.a) this.f4634d.get());
            return fVar;
        }

        private com.disney.id.android.F Z(com.disney.id.android.F f5) {
            com.disney.id.android.G.d(f5, (X3.d) this.f4648r.get());
            com.disney.id.android.G.b(f5, (Context) this.f4633c.get());
            com.disney.id.android.G.e(f5, (Z) this.f4637g.get());
            com.disney.id.android.G.a(f5, (InterfaceC1121f) this.f4636f.get());
            com.disney.id.android.G.c(f5, (Y3.a) this.f4634d.get());
            return f5;
        }

        private com.disney.id.android.H a0(com.disney.id.android.H h5) {
            com.disney.id.android.I.a(h5, (X3.d) this.f4648r.get());
            return h5;
        }

        private J b0(J j5) {
            K.e(j5, (Y3.a) this.f4634d.get());
            K.g(j5, (Z) this.f4637g.get());
            K.a(j5, (Xa.a) this.f4644n.get());
            K.f(j5, (Y) this.f4642l.get());
            K.c(j5, (InterfaceC1126k) this.f4638h.get());
            K.h(j5, (b4.n) this.f4640j.get());
            K.d(j5, (InterfaceC1133m) this.f4650t.get());
            K.b(j5, (Context) this.f4633c.get());
            K.i(j5, (com.disney.id.android.lightbox.r) this.f4643m.get());
            return j5;
        }

        private M c0(M m5) {
            N.c(m5, (X3.c) this.f4649s.get());
            N.b(m5, (Y3.a) this.f4634d.get());
            N.a(m5, (InterfaceC1121f) this.f4636f.get());
            N.e(m5, (Z) this.f4637g.get());
            N.f(m5, (b4.n) this.f4640j.get());
            N.d(m5, (X) this.f4655y.get());
            return m5;
        }

        private OneIDSession d0(OneIDSession oneIDSession) {
            O.a(oneIDSession, (Context) this.f4633c.get());
            O.g(oneIDSession, (Y3.a) this.f4634d.get());
            O.c(oneIDSession, (InterfaceC1123h) this.f4635e.get());
            O.k(oneIDSession, (X3.d) this.f4648r.get());
            O.h(oneIDSession, (X3.c) this.f4649s.get());
            O.b(oneIDSession, (InterfaceC1121f) this.f4636f.get());
            O.l(oneIDSession, (Z) this.f4637g.get());
            O.e(oneIDSession, (InterfaceC1126k) this.f4638h.get());
            O.m(oneIDSession, (b4.n) this.f4640j.get());
            O.d(oneIDSession, (GCService) this.f4647q.get());
            O.j(oneIDSession, (Y) this.f4642l.get());
            O.i(oneIDSession, (V) this.f4653w.get());
            O.f(oneIDSession, (InterfaceC1127l) this.f4651u.get());
            return oneIDSession;
        }

        private b4.j e0(b4.j jVar) {
            b4.l.e(jVar, (Y3.a) this.f4634d.get());
            b4.l.h(jVar, (Z) this.f4637g.get());
            b4.l.c(jVar, (b4.d) this.f4654x.get());
            b4.l.f(jVar, (InterfaceC1134n) this.f4639i.get());
            b4.l.a(jVar, (InterfaceC1121f) this.f4636f.get());
            b4.l.d(jVar, (InterfaceC1126k) this.f4638h.get());
            b4.l.g(jVar, (X) this.f4655y.get());
            b4.l.b(jVar, (InterfaceC1123h) this.f4635e.get());
            return jVar;
        }

        private com.disney.id.android.lightbox.p f0(com.disney.id.android.lightbox.p pVar) {
            com.disney.id.android.lightbox.t.c(pVar, (X3.c) this.f4649s.get());
            com.disney.id.android.lightbox.t.b(pVar, (Y3.a) this.f4634d.get());
            com.disney.id.android.lightbox.t.a(pVar, (Xa.a) this.f4644n.get());
            com.disney.id.android.lightbox.t.e(pVar, (b4.n) this.f4640j.get());
            com.disney.id.android.lightbox.t.d(pVar, (Z) this.f4637g.get());
            return pVar;
        }

        private com.disney.id.android.lightbox.r g0(com.disney.id.android.lightbox.r rVar) {
            com.disney.id.android.lightbox.s.a(rVar, (Y3.a) this.f4634d.get());
            com.disney.id.android.lightbox.s.c(rVar, (b4.n) this.f4640j.get());
            com.disney.id.android.lightbox.s.b(rVar, (Z) this.f4637g.get());
            return rVar;
        }

        private OptionalConfigs h0(OptionalConfigs optionalConfigs) {
            T.a(optionalConfigs, (Y3.a) this.f4634d.get());
            return optionalConfigs;
        }

        private PeriodicSCALPBundlerWorker i0(PeriodicSCALPBundlerWorker periodicSCALPBundlerWorker) {
            U.d(periodicSCALPBundlerWorker, (b4.n) this.f4640j.get());
            U.c(periodicSCALPBundlerWorker, (Z) this.f4637g.get());
            U.a(periodicSCALPBundlerWorker, (InterfaceC1133m) this.f4650t.get());
            U.b(periodicSCALPBundlerWorker, (W) this.f4652v.get());
            return periodicSCALPBundlerWorker;
        }

        private a4.i j0(a4.i iVar) {
            a4.j.a(iVar, (Y3.a) this.f4634d.get());
            a4.j.b(iVar, (b4.n) this.f4640j.get());
            return iVar;
        }

        private a0 k0(a0 a0Var) {
            b0.a(a0Var, (X3.d) this.f4648r.get());
            return a0Var;
        }

        private Z3.a l0(Z3.a aVar) {
            Z3.b.a(aVar, (BundlerService) this.f4630E.get());
            Z3.b.d(aVar, (b4.n) this.f4640j.get());
            Z3.b.c(aVar, (Z) this.f4637g.get());
            Z3.b.b(aVar, (Y3.a) this.f4634d.get());
            return aVar;
        }

        private WebToNativeBridgeBase m0(WebToNativeBridgeBase webToNativeBridgeBase) {
            com.disney.id.android.lightbox.A.c(webToNativeBridgeBase, (Y3.a) this.f4634d.get());
            com.disney.id.android.lightbox.A.a(webToNativeBridgeBase, (Context) this.f4633c.get());
            com.disney.id.android.lightbox.A.g(webToNativeBridgeBase, (b4.n) this.f4640j.get());
            com.disney.id.android.lightbox.A.e(webToNativeBridgeBase, (X3.d) this.f4648r.get());
            com.disney.id.android.lightbox.A.f(webToNativeBridgeBase, (Z) this.f4637g.get());
            com.disney.id.android.lightbox.A.b(webToNativeBridgeBase, (InterfaceC1117b) this.f4628C.get());
            com.disney.id.android.lightbox.A.d(webToNativeBridgeBase, (Y) this.f4642l.get());
            return webToNativeBridgeBase;
        }

        private com.disney.id.android.lightbox.C n0(com.disney.id.android.lightbox.C c5) {
            com.disney.id.android.lightbox.D.a(c5, (Y3.a) this.f4634d.get());
            com.disney.id.android.lightbox.D.b(c5, (b4.n) this.f4640j.get());
            return c5;
        }

        private WebViewBridgeV4 o0(WebViewBridgeV4 webViewBridgeV4) {
            com.disney.id.android.lightbox.E.a(webViewBridgeV4, (Y3.a) this.f4634d.get());
            com.disney.id.android.lightbox.E.b(webViewBridgeV4, (b4.n) this.f4640j.get());
            return webViewBridgeV4;
        }

        @Override // V3.InterfaceC0716c
        public void A(C1144y c1144y) {
            W(c1144y);
        }

        @Override // V3.InterfaceC0716c
        public void B(a4.a aVar) {
            J(aVar);
        }

        @Override // V3.InterfaceC0716c
        public void C(a4.g gVar) {
            P(gVar);
        }

        @Override // V3.InterfaceC0716c
        public void E(Xa.c cVar) {
            V(cVar);
        }

        @Override // V3.InterfaceC0716c
        public void F(b4.e eVar) {
            S(eVar);
        }

        @Override // V3.InterfaceC0716c
        public void G(b4.h hVar) {
            X(hVar);
        }

        @Override // V3.InterfaceC0716c
        public void a(b4.a aVar) {
            M(aVar);
        }

        @Override // V3.InterfaceC0716c
        public void b(X3.f fVar) {
            Y(fVar);
        }

        @Override // V3.InterfaceC0716c
        public void c(Z3.a aVar) {
            l0(aVar);
        }

        @Override // V3.InterfaceC0716c
        public void d(a4.i iVar) {
            j0(iVar);
        }

        @Override // V3.InterfaceC0716c
        public void e(U3.b bVar) {
            K(bVar);
        }

        @Override // V3.InterfaceC0716c
        public void f(X3.a aVar) {
            O(aVar);
        }

        @Override // V3.InterfaceC0716c
        public void g(LightboxConfig lightboxConfig) {
            R(lightboxConfig);
        }

        @Override // V3.InterfaceC0716c
        public void h(com.disney.id.android.lightbox.C c5) {
            n0(c5);
        }

        @Override // V3.InterfaceC0716c
        public void i(WebToNativeBridgeBase webToNativeBridgeBase) {
            m0(webToNativeBridgeBase);
        }

        @Override // V3.InterfaceC0716c
        public void j(com.disney.id.android.lightbox.r rVar) {
            g0(rVar);
        }

        @Override // V3.InterfaceC0716c
        public void k(C1130c c1130c) {
            L(c1130c);
        }

        @Override // V3.InterfaceC0716c
        public void l(C1119d c1119d) {
            N(c1119d);
        }

        @Override // V3.InterfaceC0716c
        public void m(com.disney.id.android.H h5) {
            a0(h5);
        }

        @Override // V3.InterfaceC0716c
        public void n(b4.j jVar) {
            e0(jVar);
        }

        @Override // V3.InterfaceC0716c
        public void o(OneIDSession oneIDSession) {
            d0(oneIDSession);
        }

        @Override // V3.InterfaceC0716c
        public void p(C1136p c1136p) {
            T(c1136p);
        }

        @Override // V3.InterfaceC0716c
        public void q(C1138s c1138s) {
            U(c1138s);
        }

        @Override // V3.InterfaceC0716c
        public void r(PeriodicSCALPBundlerWorker periodicSCALPBundlerWorker) {
            i0(periodicSCALPBundlerWorker);
        }

        @Override // V3.InterfaceC0716c
        public void s(com.disney.id.android.lightbox.p pVar) {
            f0(pVar);
        }

        @Override // V3.InterfaceC0716c
        public void t(OptionalConfigs optionalConfigs) {
            h0(optionalConfigs);
        }

        @Override // V3.InterfaceC0716c
        public void u(WebViewBridgeV4 webViewBridgeV4) {
            o0(webViewBridgeV4);
        }

        @Override // V3.InterfaceC0716c
        public void v(a0 a0Var) {
            k0(a0Var);
        }

        @Override // V3.InterfaceC0716c
        public void w(LightboxActivity lightboxActivity) {
            Q(lightboxActivity);
        }

        @Override // V3.InterfaceC0716c
        public void x(J j5) {
            b0(j5);
        }

        @Override // V3.InterfaceC0716c
        public void y(com.disney.id.android.F f5) {
            Z(f5);
        }

        @Override // V3.InterfaceC0716c
        public void z(M m5) {
            c0(m5);
        }

        private b(C0718e c0718e) {
            this.f4632b = this;
            this.f4631a = c0718e;
            I(c0718e);
        }

        @Override // V3.InterfaceC0716c
        public void D(InterfaceC1121f interfaceC1121f) {
        }

        @Override // V3.InterfaceC0716c
        public void H(X3.e eVar) {
        }
    }

    public static C0055a a() {
        return new C0055a();
    }
}
