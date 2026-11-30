package b7;

import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
public interface c0 extends c1 {

    public interface a extends c1.a<c0> {
        void f(c0 c0Var);
    }

    long a(long j, l6.d0 d0Var);

    @Override // b7.c1
    boolean b(androidx.media3.exoplayer.k1 k1Var);

    void c(a aVar, long j);

    void discardBuffer(long j, boolean z);

    long g(e7.r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j);

    @Override // b7.c1
    long getBufferedPositionUs();

    @Override // b7.c1
    long getNextLoadPositionUs();

    l1 getTrackGroups();

    @Override // b7.c1
    boolean isLoading();

    void maybeThrowPrepareError() throws IOException;

    long readDiscontinuity();

    @Override // b7.c1
    void reevaluateBuffer(long j);

    long seekToUs(long j);
}
