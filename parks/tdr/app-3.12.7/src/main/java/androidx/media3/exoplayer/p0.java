package androidx.media3.exoplayer;

import M0.InterfaceC1468c;
import R0.u1;
import java.io.IOException;

/* JADX INFO: compiled from: Renderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface p0 extends n0.b {

    /* JADX INFO: compiled from: Renderer.java */
    public interface a {
        void a();

        void b();
    }

    void B() throws IOException;

    boolean E();

    void H(int i10, u1 u1Var, InterfaceC1468c interfaceC1468c);

    default long I(long j10, long j11) {
        return 10000L;
    }

    q0 K();

    long Q();

    void R(long j10) throws ExoPlaybackException;

    Q0.o S();

    void b();

    boolean d();

    boolean e();

    void g();

    String getName();

    int getState();

    int h();

    void i(long j10, long j11) throws ExoPlaybackException;

    X0.q j();

    boolean l();

    void q(J0.r[] rVarArr, X0.q qVar, long j10, long j11, androidx.media3.exoplayer.source.r.b bVar) throws ExoPlaybackException;

    void r();

    void start() throws ExoPlaybackException;

    void stop();

    void v(J0.E e10);

    void x(Q0.p pVar, J0.r[] rVarArr, X0.q qVar, long j10, boolean z10, boolean z11, long j11, long j12, androidx.media3.exoplayer.source.r.b bVar) throws ExoPlaybackException;

    default void a() {
    }

    default void f() {
    }

    default void N(float f10, float f11) throws ExoPlaybackException {
    }
}
