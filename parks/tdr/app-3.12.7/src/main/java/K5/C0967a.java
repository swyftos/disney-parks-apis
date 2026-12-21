package K5;

import java.io.IOException;

/* JADX INFO: renamed from: K5.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C0967a implements U5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final U5.a f4570a = new C0967a();

    /* JADX INFO: renamed from: K5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class C0071a implements T5.c<A.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0071a f4571a = new C0071a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f4572b = T5.b.d("pid");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f4573c = T5.b.d("processName");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final T5.b f4574d = T5.b.d("reasonCode");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final T5.b f4575e = T5.b.d("importance");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final T5.b f4576f = T5.b.d("pss");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final T5.b f4577g = T5.b.d("rss");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final T5.b f4578h = T5.b.d("timestamp");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final T5.b f4579i = T5.b.d("traceFile");

        private C0071a() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.a aVar, T5.d dVar) throws IOException {
            dVar.d(f4572b, aVar.c());
            dVar.e(f4573c, aVar.d());
            dVar.d(f4574d, aVar.f());
            dVar.d(f4575e, aVar.b());
            dVar.c(f4576f, aVar.e());
            dVar.c(f4577g, aVar.g());
            dVar.c(f4578h, aVar.h());
            dVar.e(f4579i, aVar.i());
        }
    }

    /* JADX INFO: renamed from: K5.a$b */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class b implements T5.c<A.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f4580a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f4581b = T5.b.d("key");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f4582c = T5.b.d("value");

        private b() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.c cVar, T5.d dVar) throws IOException {
            dVar.e(f4581b, cVar.b());
            dVar.e(f4582c, cVar.c());
        }
    }

    /* JADX INFO: renamed from: K5.a$c */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class c implements T5.c<A> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f4583a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f4584b = T5.b.d("sdkVersion");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f4585c = T5.b.d("gmpAppId");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final T5.b f4586d = T5.b.d("platform");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final T5.b f4587e = T5.b.d("installationUuid");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final T5.b f4588f = T5.b.d("buildVersion");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final T5.b f4589g = T5.b.d("displayVersion");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final T5.b f4590h = T5.b.d("session");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final T5.b f4591i = T5.b.d("ndkPayload");

        private c() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A a10, T5.d dVar) throws IOException {
            dVar.e(f4584b, a10.i());
            dVar.e(f4585c, a10.e());
            dVar.d(f4586d, a10.h());
            dVar.e(f4587e, a10.f());
            dVar.e(f4588f, a10.c());
            dVar.e(f4589g, a10.d());
            dVar.e(f4590h, a10.j());
            dVar.e(f4591i, a10.g());
        }
    }

    /* JADX INFO: renamed from: K5.a$d */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class d implements T5.c<A.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f4592a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f4593b = T5.b.d("files");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f4594c = T5.b.d("orgId");

        private d() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.d dVar, T5.d dVar2) throws IOException {
            dVar2.e(f4593b, dVar.b());
            dVar2.e(f4594c, dVar.c());
        }
    }

    /* JADX INFO: renamed from: K5.a$e */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class e implements T5.c<A.d.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f4595a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f4596b = T5.b.d("filename");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f4597c = T5.b.d("contents");

        private e() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.d.b bVar, T5.d dVar) throws IOException {
            dVar.e(f4596b, bVar.c());
            dVar.e(f4597c, bVar.b());
        }
    }

    /* JADX INFO: renamed from: K5.a$f */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class f implements T5.c<A.e.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f4598a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f4599b = T5.b.d("identifier");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f4600c = T5.b.d("version");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final T5.b f4601d = T5.b.d("displayVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final T5.b f4602e = T5.b.d("organization");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final T5.b f4603f = T5.b.d("installationUuid");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final T5.b f4604g = T5.b.d("developmentPlatform");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final T5.b f4605h = T5.b.d("developmentPlatformVersion");

        private f() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.a aVar, T5.d dVar) throws IOException {
            dVar.e(f4599b, aVar.e());
            dVar.e(f4600c, aVar.h());
            dVar.e(f4601d, aVar.d());
            dVar.e(f4602e, aVar.g());
            dVar.e(f4603f, aVar.f());
            dVar.e(f4604g, aVar.b());
            dVar.e(f4605h, aVar.c());
        }
    }

    /* JADX INFO: renamed from: K5.a$g */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class g implements T5.c<A.e.a.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final g f4606a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f4607b = T5.b.d("clsId");

        private g() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.a.b bVar, T5.d dVar) throws IOException {
            dVar.e(f4607b, bVar.a());
        }
    }

    /* JADX INFO: renamed from: K5.a$h */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class h implements T5.c<A.e.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final h f4608a = new h();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f4609b = T5.b.d("arch");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f4610c = T5.b.d("model");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final T5.b f4611d = T5.b.d("cores");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final T5.b f4612e = T5.b.d("ram");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final T5.b f4613f = T5.b.d("diskSpace");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final T5.b f4614g = T5.b.d("simulator");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final T5.b f4615h = T5.b.d("state");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final T5.b f4616i = T5.b.d("manufacturer");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final T5.b f4617j = T5.b.d("modelClass");

        private h() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.c cVar, T5.d dVar) throws IOException {
            dVar.d(f4609b, cVar.b());
            dVar.e(f4610c, cVar.f());
            dVar.d(f4611d, cVar.c());
            dVar.c(f4612e, cVar.h());
            dVar.c(f4613f, cVar.d());
            dVar.b(f4614g, cVar.j());
            dVar.d(f4615h, cVar.i());
            dVar.e(f4616i, cVar.e());
            dVar.e(f4617j, cVar.g());
        }
    }

    /* JADX INFO: renamed from: K5.a$i */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class i implements T5.c<A.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final i f4618a = new i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f4619b = T5.b.d("generator");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f4620c = T5.b.d("identifier");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final T5.b f4621d = T5.b.d("startedAt");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final T5.b f4622e = T5.b.d("endedAt");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final T5.b f4623f = T5.b.d("crashed");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final T5.b f4624g = T5.b.d("app");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final T5.b f4625h = T5.b.d("user");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final T5.b f4626i = T5.b.d("os");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final T5.b f4627j = T5.b.d("device");

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final T5.b f4628k = T5.b.d("events");

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final T5.b f4629l = T5.b.d("generatorType");

        private i() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e eVar, T5.d dVar) throws IOException {
            dVar.e(f4619b, eVar.f());
            dVar.e(f4620c, eVar.i());
            dVar.c(f4621d, eVar.k());
            dVar.e(f4622e, eVar.d());
            dVar.b(f4623f, eVar.m());
            dVar.e(f4624g, eVar.b());
            dVar.e(f4625h, eVar.l());
            dVar.e(f4626i, eVar.j());
            dVar.e(f4627j, eVar.c());
            dVar.e(f4628k, eVar.e());
            dVar.d(f4629l, eVar.g());
        }
    }

    /* JADX INFO: renamed from: K5.a$j */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class j implements T5.c<A.e.d.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f4630a = new j();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f4631b = T5.b.d("execution");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f4632c = T5.b.d("customAttributes");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final T5.b f4633d = T5.b.d("internalKeys");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final T5.b f4634e = T5.b.d("background");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final T5.b f4635f = T5.b.d("uiOrientation");

        private j() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.d.a aVar, T5.d dVar) throws IOException {
            dVar.e(f4631b, aVar.d());
            dVar.e(f4632c, aVar.c());
            dVar.e(f4633d, aVar.e());
            dVar.e(f4634e, aVar.b());
            dVar.d(f4635f, aVar.f());
        }
    }

    /* JADX INFO: renamed from: K5.a$k */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class k implements T5.c<A.e.d.a.b.AbstractC0059a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final k f4636a = new k();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f4637b = T5.b.d("baseAddress");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f4638c = T5.b.d("size");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final T5.b f4639d = T5.b.d("name");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final T5.b f4640e = T5.b.d("uuid");

        private k() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.d.a.b.AbstractC0059a abstractC0059a, T5.d dVar) throws IOException {
            dVar.c(f4637b, abstractC0059a.b());
            dVar.c(f4638c, abstractC0059a.d());
            dVar.e(f4639d, abstractC0059a.c());
            dVar.e(f4640e, abstractC0059a.f());
        }
    }

    /* JADX INFO: renamed from: K5.a$l */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class l implements T5.c<A.e.d.a.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final l f4641a = new l();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f4642b = T5.b.d("threads");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f4643c = T5.b.d("exception");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final T5.b f4644d = T5.b.d("appExitInfo");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final T5.b f4645e = T5.b.d("signal");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final T5.b f4646f = T5.b.d("binaries");

        private l() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.d.a.b bVar, T5.d dVar) throws IOException {
            dVar.e(f4642b, bVar.f());
            dVar.e(f4643c, bVar.d());
            dVar.e(f4644d, bVar.b());
            dVar.e(f4645e, bVar.e());
            dVar.e(f4646f, bVar.c());
        }
    }

    /* JADX INFO: renamed from: K5.a$m */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class m implements T5.c<A.e.d.a.b.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final m f4647a = new m();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f4648b = T5.b.d("type");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f4649c = T5.b.d("reason");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final T5.b f4650d = T5.b.d("frames");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final T5.b f4651e = T5.b.d("causedBy");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final T5.b f4652f = T5.b.d("overflowCount");

        private m() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.d.a.b.c cVar, T5.d dVar) throws IOException {
            dVar.e(f4648b, cVar.f());
            dVar.e(f4649c, cVar.e());
            dVar.e(f4650d, cVar.c());
            dVar.e(f4651e, cVar.b());
            dVar.d(f4652f, cVar.d());
        }
    }

    /* JADX INFO: renamed from: K5.a$n */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class n implements T5.c<A.e.d.a.b.AbstractC0063d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final n f4653a = new n();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f4654b = T5.b.d("name");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f4655c = T5.b.d("code");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final T5.b f4656d = T5.b.d("address");

        private n() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.d.a.b.AbstractC0063d abstractC0063d, T5.d dVar) throws IOException {
            dVar.e(f4654b, abstractC0063d.d());
            dVar.e(f4655c, abstractC0063d.c());
            dVar.c(f4656d, abstractC0063d.b());
        }
    }

    /* JADX INFO: renamed from: K5.a$o */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class o implements T5.c<A.e.d.a.b.AbstractC0065e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final o f4657a = new o();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f4658b = T5.b.d("name");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f4659c = T5.b.d("importance");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final T5.b f4660d = T5.b.d("frames");

        private o() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.d.a.b.AbstractC0065e abstractC0065e, T5.d dVar) throws IOException {
            dVar.e(f4658b, abstractC0065e.d());
            dVar.d(f4659c, abstractC0065e.c());
            dVar.e(f4660d, abstractC0065e.b());
        }
    }

    /* JADX INFO: renamed from: K5.a$p */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class p implements T5.c<A.e.d.a.b.AbstractC0065e.AbstractC0067b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final p f4661a = new p();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f4662b = T5.b.d("pc");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f4663c = T5.b.d("symbol");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final T5.b f4664d = T5.b.d("file");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final T5.b f4665e = T5.b.d("offset");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final T5.b f4666f = T5.b.d("importance");

        private p() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.d.a.b.AbstractC0065e.AbstractC0067b abstractC0067b, T5.d dVar) throws IOException {
            dVar.c(f4662b, abstractC0067b.e());
            dVar.e(f4663c, abstractC0067b.f());
            dVar.e(f4664d, abstractC0067b.b());
            dVar.c(f4665e, abstractC0067b.d());
            dVar.d(f4666f, abstractC0067b.c());
        }
    }

    /* JADX INFO: renamed from: K5.a$q */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class q implements T5.c<A.e.d.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final q f4667a = new q();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f4668b = T5.b.d("batteryLevel");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f4669c = T5.b.d("batteryVelocity");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final T5.b f4670d = T5.b.d("proximityOn");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final T5.b f4671e = T5.b.d("orientation");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final T5.b f4672f = T5.b.d("ramUsed");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final T5.b f4673g = T5.b.d("diskUsed");

        private q() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.d.c cVar, T5.d dVar) throws IOException {
            dVar.e(f4668b, cVar.b());
            dVar.d(f4669c, cVar.c());
            dVar.b(f4670d, cVar.g());
            dVar.d(f4671e, cVar.e());
            dVar.c(f4672f, cVar.f());
            dVar.c(f4673g, cVar.d());
        }
    }

    /* JADX INFO: renamed from: K5.a$r */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class r implements T5.c<A.e.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final r f4674a = new r();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f4675b = T5.b.d("timestamp");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f4676c = T5.b.d("type");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final T5.b f4677d = T5.b.d("app");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final T5.b f4678e = T5.b.d("device");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final T5.b f4679f = T5.b.d("log");

        private r() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.d dVar, T5.d dVar2) throws IOException {
            dVar2.c(f4675b, dVar.e());
            dVar2.e(f4676c, dVar.f());
            dVar2.e(f4677d, dVar.b());
            dVar2.e(f4678e, dVar.c());
            dVar2.e(f4679f, dVar.d());
        }
    }

    /* JADX INFO: renamed from: K5.a$s */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class s implements T5.c<A.e.d.AbstractC0069d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final s f4680a = new s();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f4681b = T5.b.d("content");

        private s() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.d.AbstractC0069d abstractC0069d, T5.d dVar) throws IOException {
            dVar.e(f4681b, abstractC0069d.b());
        }
    }

    /* JADX INFO: renamed from: K5.a$t */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class t implements T5.c<A.e.AbstractC0070e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final t f4682a = new t();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f4683b = T5.b.d("platform");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f4684c = T5.b.d("version");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final T5.b f4685d = T5.b.d("buildVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final T5.b f4686e = T5.b.d("jailbroken");

        private t() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.AbstractC0070e abstractC0070e, T5.d dVar) throws IOException {
            dVar.d(f4683b, abstractC0070e.c());
            dVar.e(f4684c, abstractC0070e.d());
            dVar.e(f4685d, abstractC0070e.b());
            dVar.b(f4686e, abstractC0070e.e());
        }
    }

    /* JADX INFO: renamed from: K5.a$u */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class u implements T5.c<A.e.f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final u f4687a = new u();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f4688b = T5.b.d("identifier");

        private u() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(A.e.f fVar, T5.d dVar) throws IOException {
            dVar.e(f4688b, fVar.b());
        }
    }

    private C0967a() {
    }

    @Override // U5.a
    public void a(U5.b<?> bVar) {
        c cVar = c.f4583a;
        bVar.a(A.class, cVar);
        bVar.a(C0968b.class, cVar);
        i iVar = i.f4618a;
        bVar.a(A.e.class, iVar);
        bVar.a(K5.g.class, iVar);
        f fVar = f.f4598a;
        bVar.a(A.e.a.class, fVar);
        bVar.a(K5.h.class, fVar);
        g gVar = g.f4606a;
        bVar.a(A.e.a.b.class, gVar);
        bVar.a(K5.i.class, gVar);
        u uVar = u.f4687a;
        bVar.a(A.e.f.class, uVar);
        bVar.a(v.class, uVar);
        t tVar = t.f4682a;
        bVar.a(A.e.AbstractC0070e.class, tVar);
        bVar.a(K5.u.class, tVar);
        h hVar = h.f4608a;
        bVar.a(A.e.c.class, hVar);
        bVar.a(K5.j.class, hVar);
        r rVar = r.f4674a;
        bVar.a(A.e.d.class, rVar);
        bVar.a(K5.k.class, rVar);
        j jVar = j.f4630a;
        bVar.a(A.e.d.a.class, jVar);
        bVar.a(K5.l.class, jVar);
        l lVar = l.f4641a;
        bVar.a(A.e.d.a.b.class, lVar);
        bVar.a(K5.m.class, lVar);
        o oVar = o.f4657a;
        bVar.a(A.e.d.a.b.AbstractC0065e.class, oVar);
        bVar.a(K5.q.class, oVar);
        p pVar = p.f4661a;
        bVar.a(A.e.d.a.b.AbstractC0065e.AbstractC0067b.class, pVar);
        bVar.a(K5.r.class, pVar);
        m mVar = m.f4647a;
        bVar.a(A.e.d.a.b.c.class, mVar);
        bVar.a(K5.o.class, mVar);
        C0071a c0071a = C0071a.f4571a;
        bVar.a(A.a.class, c0071a);
        bVar.a(C0969c.class, c0071a);
        n nVar = n.f4653a;
        bVar.a(A.e.d.a.b.AbstractC0063d.class, nVar);
        bVar.a(K5.p.class, nVar);
        k kVar = k.f4636a;
        bVar.a(A.e.d.a.b.AbstractC0059a.class, kVar);
        bVar.a(K5.n.class, kVar);
        b bVar2 = b.f4580a;
        bVar.a(A.c.class, bVar2);
        bVar.a(K5.d.class, bVar2);
        q qVar = q.f4667a;
        bVar.a(A.e.d.c.class, qVar);
        bVar.a(K5.s.class, qVar);
        s sVar = s.f4680a;
        bVar.a(A.e.d.AbstractC0069d.class, sVar);
        bVar.a(K5.t.class, sVar);
        d dVar = d.f4592a;
        bVar.a(A.d.class, dVar);
        bVar.a(K5.e.class, dVar);
        e eVar = e.f4595a;
        bVar.a(A.d.b.class, eVar);
        bVar.a(K5.f.class, eVar);
    }
}
