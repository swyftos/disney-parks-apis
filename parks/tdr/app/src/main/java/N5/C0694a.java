package N5;

import java.io.IOException;

/* JADX INFO: renamed from: N5.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0694a implements X5.a {
    public static final X5.a a = new C0694a();

    /* JADX INFO: renamed from: N5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class C0027a implements W5.c<A.a> {
        static final C0027a a = new C0027a();
        private static final W5.b b = W5.b.d("pid");
        private static final W5.b c = W5.b.d("processName");
        private static final W5.b d = W5.b.d("reasonCode");
        private static final W5.b e = W5.b.d("importance");
        private static final W5.b f = W5.b.d("pss");
        private static final W5.b g = W5.b.d("rss");
        private static final W5.b h = W5.b.d("timestamp");
        private static final W5.b i = W5.b.d("traceFile");

        private C0027a() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.a aVar, W5.d dVar) throws IOException {
            dVar.c(b, aVar.c());
            dVar.a(c, aVar.d());
            dVar.c(d, aVar.f());
            dVar.c(e, aVar.b());
            dVar.d(f, aVar.e());
            dVar.d(g, aVar.g());
            dVar.d(h, aVar.h());
            dVar.a(i, aVar.i());
        }
    }

    /* JADX INFO: renamed from: N5.a$b */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class b implements W5.c<A.c> {
        static final b a = new b();
        private static final W5.b b = W5.b.d("key");
        private static final W5.b c = W5.b.d("value");

        private b() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.c cVar, W5.d dVar) throws IOException {
            dVar.a(b, cVar.b());
            dVar.a(c, cVar.c());
        }
    }

    /* JADX INFO: renamed from: N5.a$c */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class c implements W5.c<A> {
        static final c a = new c();
        private static final W5.b b = W5.b.d("sdkVersion");
        private static final W5.b c = W5.b.d("gmpAppId");
        private static final W5.b d = W5.b.d("platform");
        private static final W5.b e = W5.b.d("installationUuid");
        private static final W5.b f = W5.b.d("buildVersion");
        private static final W5.b g = W5.b.d("displayVersion");
        private static final W5.b h = W5.b.d("session");
        private static final W5.b i = W5.b.d("ndkPayload");

        private c() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A a2, W5.d dVar) throws IOException {
            dVar.a(b, a2.i());
            dVar.a(c, a2.e());
            dVar.c(d, a2.h());
            dVar.a(e, a2.f());
            dVar.a(f, a2.c());
            dVar.a(g, a2.d());
            dVar.a(h, a2.j());
            dVar.a(i, a2.g());
        }
    }

    /* JADX INFO: renamed from: N5.a$d */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class d implements W5.c<A.d> {
        static final d a = new d();
        private static final W5.b b = W5.b.d("files");
        private static final W5.b c = W5.b.d("orgId");

        private d() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.d dVar, W5.d dVar2) throws IOException {
            dVar2.a(b, dVar.b());
            dVar2.a(c, dVar.c());
        }
    }

    /* JADX INFO: renamed from: N5.a$e */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class e implements W5.c<A.d.b> {
        static final e a = new e();
        private static final W5.b b = W5.b.d("filename");
        private static final W5.b c = W5.b.d("contents");

        private e() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.d.b bVar, W5.d dVar) throws IOException {
            dVar.a(b, bVar.c());
            dVar.a(c, bVar.b());
        }
    }

    /* JADX INFO: renamed from: N5.a$f */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class f implements W5.c<A.e.a> {
        static final f a = new f();
        private static final W5.b b = W5.b.d("identifier");
        private static final W5.b c = W5.b.d("version");
        private static final W5.b d = W5.b.d("displayVersion");
        private static final W5.b e = W5.b.d("organization");
        private static final W5.b f = W5.b.d("installationUuid");
        private static final W5.b g = W5.b.d("developmentPlatform");
        private static final W5.b h = W5.b.d("developmentPlatformVersion");

        private f() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.a aVar, W5.d dVar) throws IOException {
            dVar.a(b, aVar.e());
            dVar.a(c, aVar.h());
            dVar.a(d, aVar.d());
            dVar.a(e, aVar.g());
            dVar.a(f, aVar.f());
            dVar.a(g, aVar.b());
            dVar.a(h, aVar.c());
        }
    }

    /* JADX INFO: renamed from: N5.a$g */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class g implements W5.c<A.e.a.b> {
        static final g a = new g();
        private static final W5.b b = W5.b.d("clsId");

        private g() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.a.b bVar, W5.d dVar) throws IOException {
            dVar.a(b, bVar.a());
        }
    }

    /* JADX INFO: renamed from: N5.a$h */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class h implements W5.c<A.e.c> {
        static final h a = new h();
        private static final W5.b b = W5.b.d("arch");
        private static final W5.b c = W5.b.d("model");
        private static final W5.b d = W5.b.d("cores");
        private static final W5.b e = W5.b.d("ram");
        private static final W5.b f = W5.b.d("diskSpace");
        private static final W5.b g = W5.b.d("simulator");
        private static final W5.b h = W5.b.d("state");
        private static final W5.b i = W5.b.d("manufacturer");
        private static final W5.b j = W5.b.d("modelClass");

        private h() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.c cVar, W5.d dVar) throws IOException {
            dVar.c(b, cVar.b());
            dVar.a(c, cVar.f());
            dVar.c(d, cVar.c());
            dVar.d(e, cVar.h());
            dVar.d(f, cVar.d());
            dVar.e(g, cVar.j());
            dVar.c(h, cVar.i());
            dVar.a(i, cVar.e());
            dVar.a(j, cVar.g());
        }
    }

    /* JADX INFO: renamed from: N5.a$i */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class i implements W5.c<A.e> {
        static final i a = new i();
        private static final W5.b b = W5.b.d("generator");
        private static final W5.b c = W5.b.d("identifier");
        private static final W5.b d = W5.b.d("startedAt");
        private static final W5.b e = W5.b.d("endedAt");
        private static final W5.b f = W5.b.d("crashed");
        private static final W5.b g = W5.b.d("app");
        private static final W5.b h = W5.b.d("user");
        private static final W5.b i = W5.b.d("os");
        private static final W5.b j = W5.b.d("device");
        private static final W5.b k = W5.b.d("events");
        private static final W5.b l = W5.b.d("generatorType");

        private i() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e eVar, W5.d dVar) throws IOException {
            dVar.a(b, eVar.f());
            dVar.a(c, eVar.i());
            dVar.d(d, eVar.k());
            dVar.a(e, eVar.d());
            dVar.e(f, eVar.m());
            dVar.a(g, eVar.b());
            dVar.a(h, eVar.l());
            dVar.a(i, eVar.j());
            dVar.a(j, eVar.c());
            dVar.a(k, eVar.e());
            dVar.c(l, eVar.g());
        }
    }

    /* JADX INFO: renamed from: N5.a$j */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class j implements W5.c<A.e.d.a> {
        static final j a = new j();
        private static final W5.b b = W5.b.d("execution");
        private static final W5.b c = W5.b.d("customAttributes");
        private static final W5.b d = W5.b.d("internalKeys");
        private static final W5.b e = W5.b.d("background");
        private static final W5.b f = W5.b.d("uiOrientation");

        private j() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.d.a aVar, W5.d dVar) throws IOException {
            dVar.a(b, aVar.d());
            dVar.a(c, aVar.c());
            dVar.a(d, aVar.e());
            dVar.a(e, aVar.b());
            dVar.c(f, aVar.f());
        }
    }

    /* JADX INFO: renamed from: N5.a$k */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class k implements W5.c<A.e.d.a.b.AbstractC0015a> {
        static final k a = new k();
        private static final W5.b b = W5.b.d("baseAddress");
        private static final W5.b c = W5.b.d("size");
        private static final W5.b d = W5.b.d("name");
        private static final W5.b e = W5.b.d("uuid");

        private k() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.d.a.b.AbstractC0015a abstractC0015a, W5.d dVar) throws IOException {
            dVar.d(b, abstractC0015a.b());
            dVar.d(c, abstractC0015a.d());
            dVar.a(d, abstractC0015a.c());
            dVar.a(e, abstractC0015a.f());
        }
    }

    /* JADX INFO: renamed from: N5.a$l */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class l implements W5.c<A.e.d.a.b> {
        static final l a = new l();
        private static final W5.b b = W5.b.d("threads");
        private static final W5.b c = W5.b.d("exception");
        private static final W5.b d = W5.b.d("appExitInfo");
        private static final W5.b e = W5.b.d("signal");
        private static final W5.b f = W5.b.d("binaries");

        private l() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.d.a.b bVar, W5.d dVar) throws IOException {
            dVar.a(b, bVar.f());
            dVar.a(c, bVar.d());
            dVar.a(d, bVar.b());
            dVar.a(e, bVar.e());
            dVar.a(f, bVar.c());
        }
    }

    /* JADX INFO: renamed from: N5.a$m */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class m implements W5.c<A.e.d.a.b.c> {
        static final m a = new m();
        private static final W5.b b = W5.b.d("type");
        private static final W5.b c = W5.b.d("reason");
        private static final W5.b d = W5.b.d("frames");
        private static final W5.b e = W5.b.d("causedBy");
        private static final W5.b f = W5.b.d("overflowCount");

        private m() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.d.a.b.c cVar, W5.d dVar) throws IOException {
            dVar.a(b, cVar.f());
            dVar.a(c, cVar.e());
            dVar.a(d, cVar.c());
            dVar.a(e, cVar.b());
            dVar.c(f, cVar.d());
        }
    }

    /* JADX INFO: renamed from: N5.a$n */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class n implements W5.c<A.e.d.a.b.AbstractC0019d> {
        static final n a = new n();
        private static final W5.b b = W5.b.d("name");
        private static final W5.b c = W5.b.d("code");
        private static final W5.b d = W5.b.d("address");

        private n() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.d.a.b.AbstractC0019d abstractC0019d, W5.d dVar) throws IOException {
            dVar.a(b, abstractC0019d.d());
            dVar.a(c, abstractC0019d.c());
            dVar.d(d, abstractC0019d.b());
        }
    }

    /* JADX INFO: renamed from: N5.a$o */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class o implements W5.c<A.e.d.a.b.AbstractC0021e> {
        static final o a = new o();
        private static final W5.b b = W5.b.d("name");
        private static final W5.b c = W5.b.d("importance");
        private static final W5.b d = W5.b.d("frames");

        private o() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.d.a.b.AbstractC0021e abstractC0021e, W5.d dVar) throws IOException {
            dVar.a(b, abstractC0021e.d());
            dVar.c(c, abstractC0021e.c());
            dVar.a(d, abstractC0021e.b());
        }
    }

    /* JADX INFO: renamed from: N5.a$p */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class p implements W5.c<A.e.d.a.b.AbstractC0021e.AbstractC0023b> {
        static final p a = new p();
        private static final W5.b b = W5.b.d("pc");
        private static final W5.b c = W5.b.d("symbol");
        private static final W5.b d = W5.b.d("file");
        private static final W5.b e = W5.b.d("offset");
        private static final W5.b f = W5.b.d("importance");

        private p() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.d.a.b.AbstractC0021e.AbstractC0023b abstractC0023b, W5.d dVar) throws IOException {
            dVar.d(b, abstractC0023b.e());
            dVar.a(c, abstractC0023b.f());
            dVar.a(d, abstractC0023b.b());
            dVar.d(e, abstractC0023b.d());
            dVar.c(f, abstractC0023b.c());
        }
    }

    /* JADX INFO: renamed from: N5.a$q */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class q implements W5.c<A.e.d.c> {
        static final q a = new q();
        private static final W5.b b = W5.b.d("batteryLevel");
        private static final W5.b c = W5.b.d("batteryVelocity");
        private static final W5.b d = W5.b.d("proximityOn");
        private static final W5.b e = W5.b.d("orientation");
        private static final W5.b f = W5.b.d("ramUsed");
        private static final W5.b g = W5.b.d("diskUsed");

        private q() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.d.c cVar, W5.d dVar) throws IOException {
            dVar.a(b, cVar.b());
            dVar.c(c, cVar.c());
            dVar.e(d, cVar.g());
            dVar.c(e, cVar.e());
            dVar.d(f, cVar.f());
            dVar.d(g, cVar.d());
        }
    }

    /* JADX INFO: renamed from: N5.a$r */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class r implements W5.c<A.e.d> {
        static final r a = new r();
        private static final W5.b b = W5.b.d("timestamp");
        private static final W5.b c = W5.b.d("type");
        private static final W5.b d = W5.b.d("app");
        private static final W5.b e = W5.b.d("device");
        private static final W5.b f = W5.b.d("log");

        private r() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.d dVar, W5.d dVar2) throws IOException {
            dVar2.d(b, dVar.e());
            dVar2.a(c, dVar.f());
            dVar2.a(d, dVar.b());
            dVar2.a(e, dVar.c());
            dVar2.a(f, dVar.d());
        }
    }

    /* JADX INFO: renamed from: N5.a$s */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class s implements W5.c<A.e.d.AbstractC0025d> {
        static final s a = new s();
        private static final W5.b b = W5.b.d("content");

        private s() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.d.AbstractC0025d abstractC0025d, W5.d dVar) throws IOException {
            dVar.a(b, abstractC0025d.b());
        }
    }

    /* JADX INFO: renamed from: N5.a$t */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class t implements W5.c<A.e.AbstractC0026e> {
        static final t a = new t();
        private static final W5.b b = W5.b.d("platform");
        private static final W5.b c = W5.b.d("version");
        private static final W5.b d = W5.b.d("buildVersion");
        private static final W5.b e = W5.b.d("jailbroken");

        private t() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.AbstractC0026e abstractC0026e, W5.d dVar) throws IOException {
            dVar.c(b, abstractC0026e.c());
            dVar.a(c, abstractC0026e.d());
            dVar.a(d, abstractC0026e.b());
            dVar.e(e, abstractC0026e.e());
        }
    }

    /* JADX INFO: renamed from: N5.a$u */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class u implements W5.c<A.e.f> {
        static final u a = new u();
        private static final W5.b b = W5.b.d("identifier");

        private u() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.f fVar, W5.d dVar) throws IOException {
            dVar.a(b, fVar.b());
        }
    }

    private C0694a() {
    }

    @Override // X5.a
    public void a(X5.b<?> bVar) {
        c cVar = c.a;
        bVar.a(A.class, cVar);
        bVar.a(C0695b.class, cVar);
        i iVar = i.a;
        bVar.a(A.e.class, iVar);
        bVar.a(N5.g.class, iVar);
        f fVar = f.a;
        bVar.a(A.e.a.class, fVar);
        bVar.a(N5.h.class, fVar);
        g gVar = g.a;
        bVar.a(A.e.a.b.class, gVar);
        bVar.a(N5.i.class, gVar);
        u uVar = u.a;
        bVar.a(A.e.f.class, uVar);
        bVar.a(v.class, uVar);
        t tVar = t.a;
        bVar.a(A.e.AbstractC0026e.class, tVar);
        bVar.a(N5.u.class, tVar);
        h hVar = h.a;
        bVar.a(A.e.c.class, hVar);
        bVar.a(N5.j.class, hVar);
        r rVar = r.a;
        bVar.a(A.e.d.class, rVar);
        bVar.a(N5.k.class, rVar);
        j jVar = j.a;
        bVar.a(A.e.d.a.class, jVar);
        bVar.a(N5.l.class, jVar);
        l lVar = l.a;
        bVar.a(A.e.d.a.b.class, lVar);
        bVar.a(N5.m.class, lVar);
        o oVar = o.a;
        bVar.a(A.e.d.a.b.AbstractC0021e.class, oVar);
        bVar.a(N5.q.class, oVar);
        p pVar = p.a;
        bVar.a(A.e.d.a.b.AbstractC0021e.AbstractC0023b.class, pVar);
        bVar.a(N5.r.class, pVar);
        m mVar = m.a;
        bVar.a(A.e.d.a.b.c.class, mVar);
        bVar.a(N5.o.class, mVar);
        C0027a c0027a = C0027a.a;
        bVar.a(A.a.class, c0027a);
        bVar.a(C0696c.class, c0027a);
        n nVar = n.a;
        bVar.a(A.e.d.a.b.AbstractC0019d.class, nVar);
        bVar.a(N5.p.class, nVar);
        k kVar = k.a;
        bVar.a(A.e.d.a.b.AbstractC0015a.class, kVar);
        bVar.a(N5.n.class, kVar);
        b bVar2 = b.a;
        bVar.a(A.c.class, bVar2);
        bVar.a(N5.d.class, bVar2);
        q qVar = q.a;
        bVar.a(A.e.d.c.class, qVar);
        bVar.a(N5.s.class, qVar);
        s sVar = s.a;
        bVar.a(A.e.d.AbstractC0025d.class, sVar);
        bVar.a(N5.t.class, sVar);
        d dVar = d.a;
        bVar.a(A.d.class, dVar);
        bVar.a(N5.e.class, dVar);
        e eVar = e.a;
        bVar.a(A.d.b.class, eVar);
        bVar.a(N5.f.class, eVar);
    }
}
