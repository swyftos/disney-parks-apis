package z6;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d implements q0 {
    private final e7.v a;
    private e7.q b;
    private e7.r c;

    public d(e7.v vVar) {
        this.a = vVar;
    }

    @Override // z6.q0
    public void a(long j, long j2) {
        ((e7.q) com.google.common.base.p.s(this.b)).a(j, j2);
    }

    @Override // z6.q0
    public long b() {
        e7.r rVar = this.c;
        if (rVar != null) {
            return rVar.getPosition();
        }
        return -1L;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    @Override // z6.q0
    public void c(x5.h hVar, Uri uri, Map<String, List<String>> map, long j, long j2, e7.s sVar) throws x5.w, IOException {
        e7.k kVar = new e7.k(hVar, j, j2);
        this.c = kVar;
        if (this.b != null) {
            return;
        }
        e7.q[] qVarArrD = this.a.d(uri, map);
        com.google.common.collect.j0.a aVarN = com.google.common.collect.j0.n(qVarArrD.length);
        if (qVarArrD.length == 1) {
            this.b = qVarArrD[0];
        } else {
            for (e7.q qVar : qVarArrD) {
                try {
                    if (qVar.f(kVar)) {
                        this.b = qVar;
                        com.google.common.base.p.y(true);
                        kVar.i();
                        break;
                    } else {
                        aVarN.k(qVar.e());
                        boolean z = this.b != null || kVar.getPosition() == j;
                        com.google.common.base.p.y(z);
                        kVar.i();
                    }
                } catch (EOFException unused) {
                    if (this.b != null || kVar.getPosition() == j) {
                    }
                } catch (Throwable th2) {
                    com.google.common.base.p.y(this.b != null || kVar.getPosition() == j);
                    kVar.i();
                    throw th2;
                }
                com.google.common.base.p.y(z);
                kVar.i();
            }
            if (this.b == null) {
                throw new m1("None of the available extractors (" + com.google.common.base.i.i(", ").e(com.google.common.collect.u0.n(com.google.common.collect.j0.t(qVarArrD), new com.google.common.base.h() { // from class: z6.c
                    public final Object apply(Object obj) {
                        return ((e7.q) obj).d().getClass().getSimpleName();
                    }
                })) + ") could read the stream.", (Uri) com.google.common.base.p.s(uri), aVarN.m());
            }
        }
        this.b.b(sVar);
    }

    @Override // z6.q0
    public void d() {
        e7.q qVar = this.b;
        if (qVar == null) {
            return;
        }
        e7.q qVarD = qVar.d();
        if (qVarD instanceof x7.g) {
            ((x7.g) qVarD).m();
        }
    }

    @Override // z6.q0
    public int e(e7.m0 m0Var) throws IOException {
        return ((e7.q) com.google.common.base.p.s(this.b)).c((e7.r) com.google.common.base.p.s(this.c), m0Var);
    }

    @Override // z6.q0
    public void release() {
        e7.q qVar = this.b;
        if (qVar != null) {
            qVar.release();
            this.b = null;
        }
        this.c = null;
    }
}
