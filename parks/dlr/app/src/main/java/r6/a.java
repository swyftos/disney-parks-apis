package r6;

import g8.s;
import h6.l0;
import j7.m0;
import j7.q;
import j7.r;
import java.io.IOException;
import q8.k0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a implements g {
    private static final m0 f = new m0();
    final q a;
    private final androidx.media3.common.a b;
    private final l0 c;
    private final s.a d;
    private final boolean e;

    a(q qVar, androidx.media3.common.a aVar, l0 l0Var, s.a aVar2, boolean z) {
        this.a = qVar;
        this.b = aVar;
        this.c = l0Var;
        this.d = aVar2;
        this.e = z;
    }

    @Override // r6.g
    public boolean a(r rVar) throws IOException {
        return this.a.e(rVar, f) == 0;
    }

    @Override // r6.g
    public void b(j7.s sVar) {
        this.a.b(sVar);
    }

    @Override // r6.g
    public void c() {
        this.a.seek(0L, 0L);
    }

    @Override // r6.g
    public boolean d() {
        q qVarC = this.a.c();
        return (qVarC instanceof k0) || (qVarC instanceof d8.h);
    }

    @Override // r6.g
    public boolean e() {
        q qVarC = this.a.c();
        return (qVarC instanceof q8.h) || (qVarC instanceof q8.b) || (qVarC instanceof q8.e) || (qVarC instanceof c8.g);
    }

    @Override // r6.g
    public g f() {
        q gVar;
        com.google.common.base.s.y(!d());
        q qVarC = this.a.c();
        q qVar = this.a;
        com.google.common.base.s.D(qVarC == qVar, "Can't recreate wrapped extractors. Outer type: %s", qVar.getClass());
        q qVar2 = this.a;
        if (qVar2 instanceof l) {
            gVar = new l(this.b.d, this.c, this.d, this.e);
        } else if (qVar2 instanceof q8.h) {
            gVar = new q8.h();
        } else if (qVar2 instanceof q8.b) {
            gVar = new q8.b();
        } else if (qVar2 instanceof q8.e) {
            gVar = new q8.e();
        } else {
            if (!(qVar2 instanceof c8.g)) {
                throw new IllegalStateException("Unexpected extractor type for recreation: " + this.a.getClass().getSimpleName());
            }
            gVar = new c8.g();
        }
        return new a(gVar, this.b, this.c, this.d, this.e);
    }
}
