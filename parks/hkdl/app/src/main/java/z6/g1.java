package z6;

import android.net.Uri;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Deprecated
public final class g1 extends z6.a {
    private final c6.k h;
    private final c6.g.a i;
    private final androidx.media3.common.a j;
    private final long k;
    private final androidx.media3.exoplayer.upstream.k l;
    private final boolean m;
    private final x5.d0 n;
    private final x5.r o;
    private final com.google.common.base.w<androidx.media3.exoplayer.util.b> p;
    private c6.d0 q;

    public static final class b {
        private final c6.g.a a;
        private androidx.media3.exoplayer.upstream.k b = new androidx.media3.exoplayer.upstream.j();
        private boolean c = true;
        private Object d;
        private String e;
        private com.google.common.base.w<androidx.media3.exoplayer.util.b> f;

        public b(c6.g.a aVar) {
            this.a = (c6.g.a) com.google.common.base.p.s(aVar);
        }

        public g1 a(x5.r.k kVar, long j) {
            return new g1(this.e, kVar, this.a, j, this.b, this.c, this.d, this.f);
        }

        public b b(androidx.media3.exoplayer.upstream.k kVar) {
            if (kVar == null) {
                kVar = new androidx.media3.exoplayer.upstream.j();
            }
            this.b = kVar;
            return this;
        }
    }

    @Override // z6.a
    protected void D(c6.d0 d0Var) {
        this.q = d0Var;
        E(this.n);
    }

    @Override // z6.a
    protected void F() {
    }

    @Override // z6.d0
    public x5.r a() {
        return this.o;
    }

    @Override // z6.d0
    public void b(c0 c0Var) {
        ((f1) c0Var).t();
    }

    @Override // z6.d0
    public c0 c(d0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j) {
        c6.k kVar = this.h;
        c6.g.a aVar = this.i;
        c6.d0 d0Var = this.q;
        androidx.media3.common.a aVar2 = this.j;
        long j2 = this.k;
        androidx.media3.exoplayer.upstream.k kVar2 = this.l;
        l0.a aVarY = y(bVar);
        boolean z = this.m;
        com.google.common.base.w<androidx.media3.exoplayer.util.b> wVar = this.p;
        return new f1(kVar, aVar, d0Var, aVar2, j2, kVar2, aVarY, z, wVar != null ? (androidx.media3.exoplayer.util.b) wVar.get() : null);
    }

    @Override // z6.d0
    public void g() {
    }

    private g1(String str, x5.r.k kVar, c6.g.a aVar, long j, androidx.media3.exoplayer.upstream.k kVar2, boolean z, Object obj, com.google.common.base.w<androidx.media3.exoplayer.util.b> wVar) {
        this.i = aVar;
        this.k = j;
        this.l = kVar2;
        this.m = z;
        x5.r rVarA = new x5.r.c().i(Uri.EMPTY).d(kVar.a.toString()).g(com.google.common.collect.j0.x(kVar)).h(obj).a();
        this.o = rVarA;
        androidx.media3.common.a.b bVarL0 = new androidx.media3.common.a.b().y0((String) com.google.common.base.j.a(kVar.b, "text/x-unknown")).n0(kVar.c).A0(kVar.d).w0(kVar.e).l0(kVar.f);
        String str2 = kVar.g;
        this.j = bVarL0.j0(str2 != null ? str2 : str).P();
        this.h = new c6.k.b().i(kVar.a).b(1).a();
        this.n = new e1(j, true, false, false, null, rVarA);
        this.p = wVar;
    }
}
