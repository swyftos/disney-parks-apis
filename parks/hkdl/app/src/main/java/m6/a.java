package m6;

import b8.s;
import com.google.common.base.p;
import e7.m0;
import e7.q;
import e7.r;
import java.io.IOException;
import l8.k0;
import z5.o0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a implements g {
    private static final m0 f = new m0();
    final q a;
    private final androidx.media3.common.a b;
    private final o0 c;
    private final s.a d;
    private final boolean e;

    a(q qVar, androidx.media3.common.a aVar, o0 o0Var, s.a aVar2, boolean z) {
        this.a = qVar;
        this.b = aVar;
        this.c = o0Var;
        this.d = aVar2;
        this.e = z;
    }

    @Override // m6.g
    public boolean a(r rVar) throws IOException {
        return this.a.c(rVar, f) == 0;
    }

    @Override // m6.g
    public void b(e7.s sVar) {
        this.a.b(sVar);
    }

    @Override // m6.g
    public void c() {
        this.a.a(0L, 0L);
    }

    @Override // m6.g
    public boolean d() {
        q qVarD = this.a.d();
        return (qVarD instanceof k0) || (qVarD instanceof y7.h);
    }

    @Override // m6.g
    public boolean e() {
        q qVarD = this.a.d();
        return (qVarD instanceof l8.h) || (qVarD instanceof l8.b) || (qVarD instanceof l8.e) || (qVarD instanceof x7.g);
    }

    @Override // m6.g
    public g f() {
        q gVar;
        p.y(!d());
        q qVarD = this.a.d();
        q qVar = this.a;
        p.D(qVarD == qVar, "Can't recreate wrapped extractors. Outer type: %s", qVar.getClass());
        q qVar2 = this.a;
        if (qVar2 instanceof l) {
            gVar = new l(this.b.d, this.c, this.d, this.e);
        } else if (qVar2 instanceof l8.h) {
            gVar = new l8.h();
        } else if (qVar2 instanceof l8.b) {
            gVar = new l8.b();
        } else if (qVar2 instanceof l8.e) {
            gVar = new l8.e();
        } else {
            if (!(qVar2 instanceof x7.g)) {
                throw new IllegalStateException("Unexpected extractor type for recreation: " + this.a.getClass().getSimpleName());
            }
            gVar = new x7.g();
        }
        return new a(gVar, this.b, this.c, this.d, this.e);
    }
}
