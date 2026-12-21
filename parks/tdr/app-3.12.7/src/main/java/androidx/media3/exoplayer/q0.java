package androidx.media3.exoplayer;

import android.annotation.SuppressLint;

/* JADX INFO: compiled from: RendererCapabilities.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface q0 {

    /* JADX INFO: compiled from: RendererCapabilities.java */
    public interface a {
        void a(p0 p0Var);
    }

    @SuppressLint({"WrongConstant"})
    static int C(int i10) {
        return i10 & 3584;
    }

    @SuppressLint({"WrongConstant"})
    static int G(int i10, int i11, int i12, int i13, int i14, int i15) {
        return i10 | i11 | i12 | i13 | i14 | i15;
    }

    @SuppressLint({"WrongConstant"})
    static int J(int i10) {
        return i10 & 64;
    }

    @SuppressLint({"WrongConstant"})
    static int T(int i10) {
        return i10 & 7;
    }

    @SuppressLint({"WrongConstant"})
    static int m(int i10) {
        return i10 & 384;
    }

    static boolean o(int i10, boolean z10) {
        int iT = T(i10);
        if (iT != 4) {
            return z10 && iT == 3;
        }
        return true;
    }

    static int s(int i10, int i11, int i12, int i13, int i14) {
        return G(i10, i11, i12, i13, i14, 0);
    }

    static int t(int i10, int i11, int i12, int i13) {
        return G(i10, i11, i12, 0, 128, i13);
    }

    @SuppressLint({"WrongConstant"})
    static int u(int i10) {
        return i10 & 32;
    }

    @SuppressLint({"WrongConstant"})
    static int w(int i10) {
        return i10 & 24;
    }

    static int y(int i10) {
        return t(i10, 0, 0, 0);
    }

    int P() throws ExoPlaybackException;

    int c(J0.r rVar) throws ExoPlaybackException;

    String getName();

    int h();

    default void k() {
    }

    default void L(a aVar) {
    }
}
