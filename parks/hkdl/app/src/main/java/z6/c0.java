package z6;

import androidx.media3.common.StreamKey;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface c0 extends c1 {

    public interface a extends c1.a<c0> {
        void i(c0 c0Var);
    }

    @Override // z6.c1
    boolean b();

    long c(long j, f6.l0 l0Var);

    @Override // z6.c1
    long e();

    @Override // z6.c1
    void f(long j);

    @Override // z6.c1
    boolean g(androidx.media3.exoplayer.k1 k1Var);

    @Override // z6.c1
    long h();

    default List<StreamKey> j(List<androidx.media3.exoplayer.trackselection.r> list) {
        return Collections.EMPTY_LIST;
    }

    long l(long j);

    long m();

    l1 q();

    void s(a aVar, long j);

    void u() throws IOException;

    long w(androidx.media3.exoplayer.trackselection.r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j);

    void x(long j, boolean z);
}
