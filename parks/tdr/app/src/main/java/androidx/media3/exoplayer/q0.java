package androidx.media3.exoplayer;

import android.annotation.SuppressLint;

/* JADX INFO: compiled from: RendererCapabilities.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface q0 {

    /* JADX INFO: compiled from: RendererCapabilities.java */
    public interface a {
        void a(p0 p0Var);
    }

    @SuppressLint({"WrongConstant"})
    static int B(int i5) {
        return i5 & 3584;
    }

    @SuppressLint({"WrongConstant"})
    static int G(int i5, int i6, int i7, int i8, int i9, int i10) {
        return i5 | i6 | i7 | i8 | i9 | i10;
    }

    @SuppressLint({"WrongConstant"})
    static int I(int i5) {
        return i5 & 64;
    }

    @SuppressLint({"WrongConstant"})
    static int T(int i5) {
        return i5 & 7;
    }

    @SuppressLint({"WrongConstant"})
    static int n(int i5) {
        return i5 & 384;
    }

    static boolean p(int i5, boolean z4) {
        int iT = T(i5);
        if (iT != 4) {
            return z4 && iT == 3;
        }
        return true;
    }

    static int s(int i5, int i6, int i7, int i8, int i9) {
        return G(i5, i6, i7, i8, i9, 0);
    }

    static int t(int i5, int i6, int i7, int i8) {
        return G(i5, i6, i7, 0, 128, i8);
    }

    @SuppressLint({"WrongConstant"})
    static int u(int i5) {
        return i5 & 32;
    }

    @SuppressLint({"WrongConstant"})
    static int v(int i5) {
        return i5 & 24;
    }

    static int w(int i5) {
        return t(i5, 0, 0, 0);
    }

    int O() throws ExoPlaybackException;

    int b(K0.r rVar) throws ExoPlaybackException;

    String getName();

    int h();

    default void k() {
    }

    default void K(a aVar) {
    }
}
