package b7;

import android.net.Uri;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public final class g1 extends b7.a {
    private final j6.j h;
    private final j6.f.a i;
    private final androidx.media3.common.a j;
    private final long k;
    private final f7.k l;
    private final boolean m;
    private final e6.d0 n;
    private final e6.r o;
    private final com.google.common.base.z<g7.a> p;
    private j6.x q;

    public static final class b {
        private final j6.f.a a;
        private f7.k b = new f7.j();
        private boolean c = true;
        private Object d;
        private String e;
        private com.google.common.base.z<g7.a> f;

        public b(j6.f.a aVar) {
            this.a = (j6.f.a) com.google.common.base.s.s(aVar);
        }

        public g1 a(e6.r.k kVar, long j) {
            return new g1(this.e, kVar, this.a, j, this.b, this.c, this.d, this.f);
        }

        public b b(f7.k kVar) {
            if (kVar == null) {
                kVar = new f7.j();
            }
            this.b = kVar;
            return this;
        }
    }

    @Override // b7.a
    protected void B() {
    }

    @Override // b7.d0
    public e6.r getMediaItem() {
        return this.o;
    }

    @Override // b7.d0
    public void h(c0 c0Var) {
        ((f1) c0Var).m();
    }

    @Override // b7.d0
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // b7.d0
    public c0 o(d0.b bVar, f7.b bVar2, long j) {
        j6.j jVar = this.h;
        j6.f.a aVar = this.i;
        j6.x xVar = this.q;
        androidx.media3.common.a aVar2 = this.j;
        long j2 = this.k;
        f7.k kVar = this.l;
        l0.a aVarU = u(bVar);
        boolean z = this.m;
        com.google.common.base.z<g7.a> zVar = this.p;
        return new f1(jVar, aVar, xVar, aVar2, j2, kVar, aVarU, z, zVar != null ? (g7.a) zVar.get() : null);
    }

    @Override // b7.a
    protected void z(j6.x xVar) {
        this.q = xVar;
        A(this.n);
    }

    private g1(String str, e6.r.k kVar, j6.f.a aVar, long j, f7.k kVar2, boolean z, Object obj, com.google.common.base.z<g7.a> zVar) {
        this.i = aVar;
        this.k = j;
        this.l = kVar2;
        this.m = z;
        e6.r rVarA = new e6.r.c().g(Uri.EMPTY).c(kVar.a.toString()).e(com.google.common.collect.v0.z(kVar)).f(obj).a();
        this.o = rVarA;
        androidx.media3.common.a.b bVarL0 = new androidx.media3.common.a.b().y0((String) com.google.common.base.m.a(kVar.b, "text/x-unknown")).n0(kVar.c).A0(kVar.d).w0(kVar.e).l0(kVar.f);
        String str2 = kVar.g;
        this.j = bVarL0.j0(str2 != null ? str2 : str).P();
        this.h = new j6.j.b().i(kVar.a).b(1).a();
        this.n = new e1(j, true, false, false, null, rVarA);
        this.p = zVar;
    }
}
