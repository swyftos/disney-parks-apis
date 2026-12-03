package androidx.media3.exoplayer;

import N0.InterfaceC0576c;
import S0.u1;
import java.io.IOException;

/* JADX INFO: compiled from: Renderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface p0 extends n0.b {

    /* JADX INFO: compiled from: Renderer.java */
    public interface a {
        void a();

        void b();
    }

    void A() throws IOException;

    boolean D();

    void E(R0.p pVar, K0.r[] rVarArr, Y0.q qVar, long j5, boolean z4, boolean z5, long j6, long j7, androidx.media3.exoplayer.source.r.b bVar) throws ExoPlaybackException;

    default long H(long j5, long j6) {
        return 10000L;
    }

    q0 J();

    void P(K0.E e5);

    long Q();

    void R(long j5) throws ExoPlaybackException;

    R0.o S();

    void c();

    boolean d();

    boolean e();

    void g();

    String getName();

    int getState();

    int h();

    void i(long j5, long j6) throws ExoPlaybackException;

    Y0.q j();

    boolean l();

    void m(int i5, u1 u1Var, InterfaceC0576c interfaceC0576c);

    void q(K0.r[] rVarArr, Y0.q qVar, long j5, long j6, androidx.media3.exoplayer.source.r.b bVar) throws ExoPlaybackException;

    void r();

    void start() throws ExoPlaybackException;

    void stop();

    default void a() {
    }

    default void f() {
    }

    default void M(float f5, float f6) throws ExoPlaybackException {
    }
}
