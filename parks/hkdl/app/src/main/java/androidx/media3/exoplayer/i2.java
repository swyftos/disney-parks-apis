package androidx.media3.exoplayer;

import android.annotation.SuppressLint;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface i2 {

    public interface a {
        void b(h2 h2Var);
    }

    @SuppressLint({"WrongConstant"})
    static int A(int i) {
        return i & 384;
    }

    static boolean B(int i, boolean z) {
        int iY = y(i);
        if (iY != 4) {
            return z && iY == 3;
        }
        return true;
    }

    static int E(int i, int i2, int i3, int i4, int i5) {
        return q(i, i2, i3, i4, i5, 0);
    }

    @SuppressLint({"WrongConstant"})
    static int F(int i) {
        return i & 32;
    }

    static int H(int i) {
        return g(i, 0, 0, 0);
    }

    static int g(int i, int i2, int i3, int i4) {
        return q(i, i2, i3, 0, BmTrackAnimation.TRACK_MOVE_FORWARD, i4);
    }

    @SuppressLint({"WrongConstant"})
    static int i(int i) {
        return i & 24;
    }

    @SuppressLint({"WrongConstant"})
    static int m(int i) {
        return i & 3584;
    }

    @SuppressLint({"WrongConstant"})
    static int q(int i, int i2, int i3, int i4, int i5, int i10) {
        return i | i2 | i3 | i4 | i5 | i10;
    }

    @SuppressLint({"WrongConstant"})
    static int r(int i) {
        return i & 64;
    }

    static int t(int i, int i2, int i3) {
        return q(i, i2, i3, 0, BmTrackAnimation.TRACK_MOVE_FORWARD, 0);
    }

    @SuppressLint({"WrongConstant"})
    static int y(int i) {
        return i & 7;
    }

    default void O(a aVar) {
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    int Q();

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    int a(androidx.media3.common.a aVar);

    int e();

    String getName();

    default void z() {
    }
}
