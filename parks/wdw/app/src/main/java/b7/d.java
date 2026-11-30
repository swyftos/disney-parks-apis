package b7;

import android.net.Uri;
import com.google.common.collect.q1;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public final class d implements q0 {
    private final j7.v a;
    private j7.q b;
    private j7.r c;

    public d(j7.v vVar) {
        this.a = vVar;
    }

    @Override // b7.q0
    public int a(j7.m0 m0Var) throws IOException {
        return ((j7.q) com.google.common.base.s.s(this.b)).e((j7.r) com.google.common.base.s.s(this.c), m0Var);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    @Override // b7.q0
    public void b(e6.h hVar, Uri uri, Map<String, List<String>> map, long j, long j2, j7.s sVar) throws IOException {
        j7.k kVar = new j7.k(hVar, j, j2);
        this.c = kVar;
        if (this.b != null) {
            return;
        }
        j7.q[] qVarArrCreateExtractors = this.a.createExtractors(uri, map);
        com.google.common.collect.y0.a aVarP = com.google.common.collect.y0.p(qVarArrCreateExtractors.length);
        if (qVarArrCreateExtractors.length == 1) {
            this.b = qVarArrCreateExtractors[0];
        } else {
            for (j7.q qVar : qVarArrCreateExtractors) {
                try {
                    if (qVar.f(kVar)) {
                        this.b = qVar;
                        com.google.common.base.s.y(true);
                        kVar.resetPeekPosition();
                        break;
                    } else {
                        aVarP.k(qVar.d());
                        boolean z = this.b != null || kVar.getPosition() == j;
                        com.google.common.base.s.y(z);
                        kVar.resetPeekPosition();
                    }
                } catch (EOFException unused) {
                    if (this.b != null || kVar.getPosition() == j) {
                    }
                } catch (Throwable th2) {
                    com.google.common.base.s.y(this.b != null || kVar.getPosition() == j);
                    kVar.resetPeekPosition();
                    throw th2;
                }
                com.google.common.base.s.y(z);
                kVar.resetPeekPosition();
            }
            if (this.b == null) {
                throw new m1("None of the available extractors (" + com.google.common.base.l.k(", ").f(q1.o(com.google.common.collect.y0.u(qVarArrCreateExtractors), new com.google.common.base.k() { // from class: b7.c
                    public final Object apply(Object obj) {
                        return ((j7.q) obj).c().getClass().getSimpleName();
                    }
                })) + ") could read the stream.", (Uri) com.google.common.base.s.s(uri), aVarP.m());
            }
        }
        this.b.b(sVar);
    }

    @Override // b7.q0
    public void disableSeekingOnMp3Streams() {
        j7.q qVar = this.b;
        if (qVar == null) {
            return;
        }
        j7.q qVarC = qVar.c();
        if (qVarC instanceof c8.g) {
            ((c8.g) qVarC).l();
        }
    }

    @Override // b7.q0
    public long getCurrentInputPosition() {
        j7.r rVar = this.c;
        if (rVar != null) {
            return rVar.getPosition();
        }
        return -1L;
    }

    @Override // b7.q0
    public void release() {
        j7.q qVar = this.b;
        if (qVar != null) {
            qVar.release();
            this.b = null;
        }
        this.c = null;
    }

    @Override // b7.q0
    public void seek(long j, long j2) {
        ((j7.q) com.google.common.base.s.s(this.b)).seek(j, j2);
    }
}
