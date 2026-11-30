package androidx.media3.exoplayer;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface i2 {

    public interface a {
        void a(h2 h2Var);
    }

    static int c(int i, int i2, int i3, int i4) {
        return g(i, i2, i3, 0, 128, i4);
    }

    static int create(int i) {
        return c(i, 0, 0, 0);
    }

    @SuppressLint({"WrongConstant"})
    static int e(int i) {
        return i & 3584;
    }

    @SuppressLint({"WrongConstant"})
    static int g(int i, int i2, int i3, int i4, int i5, int i10) {
        return i | i2 | i3 | i4 | i5 | i10;
    }

    @SuppressLint({"WrongConstant"})
    static int getAdaptiveSupport(int i) {
        return i & 24;
    }

    @SuppressLint({"WrongConstant"})
    static int getFormatSupport(int i) {
        return i & 7;
    }

    @SuppressLint({"WrongConstant"})
    static int getTunnelingSupport(int i) {
        return i & 32;
    }

    @SuppressLint({"WrongConstant"})
    static int h(int i) {
        return i & 64;
    }

    @SuppressLint({"WrongConstant"})
    static int m(int i) {
        return i & 384;
    }

    static boolean n(int i, boolean z) {
        int formatSupport = getFormatSupport(i);
        if (formatSupport != 4) {
            return z && formatSupport == 3;
        }
        return true;
    }

    static int r(int i, int i2, int i3, int i4, int i5) {
        return g(i, i2, i3, i4, i5, 0);
    }

    int a(androidx.media3.common.a aVar) throws m;

    String getName();

    int getTrackType();

    default void l() {
    }

    int supportsMixedMimeTypeAdaptation() throws m;

    default void v(a aVar) {
    }
}
