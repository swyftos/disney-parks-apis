package androidx.media3.exoplayer;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface h2 extends f2.b {

    public interface a {
        void a();

        void b();
    }

    default void C() {
    }

    void D();

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    void G(androidx.media3.common.a[] aVarArr, z6.b1 b1Var, long j, long j2, z6.d0.b bVar);

    void I() throws IOException;

    default boolean J(long j) {
        return false;
    }

    default long L(long j, long j2) {
        if (getState() == 1) {
            return (isReady() || isEnded()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    void M(x5.d0 d0Var);

    i2 N();

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    default void P(float f, float f2) {
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    void d(long j, long j2);

    void disable();

    int e();

    boolean f();

    String getName();

    int getState();

    boolean isEnded();

    boolean isReady();

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    void j(f6.i0 i0Var, androidx.media3.common.a[] aVarArr, z6.b1 b1Var, long j, boolean z, boolean z2, long j2, long j3, z6.d0.b bVar);

    boolean o();

    void p(int i, g6.k2 k2Var, z5.i iVar);

    default void release() {
    }

    void reset();

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    void s(long j, boolean z);

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    void start();

    void stop();

    z6.b1 v();

    long w();

    f6.f0 x();
}
