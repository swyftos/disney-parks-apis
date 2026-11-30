package com.snap.camerakit.internal;

import android.util.Pair;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ps2 {
    public static final fo1 a = new fo1();

    static {
        new jq();
    }

    public abstract int a();

    public int b(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == n(z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == n(z) ? e(z) : i + 1;
        }
        throw new IllegalStateException();
    }

    public final int c(int i, dy1 dy1Var, di2 di2Var, int i2, boolean z) {
        int i3 = h(i, dy1Var, false).c;
        if (j(i3, di2Var, 0L).n != i) {
            return i + 1;
        }
        int iB = b(i3, i2, z);
        if (iB == -1) {
            return -1;
        }
        return j(iB, di2Var, 0L).m;
    }

    public abstract int d(Object obj);

    public int e(boolean z) {
        return o() ? -1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ps2)) {
            return false;
        }
        ps2 ps2Var = (ps2) obj;
        if (ps2Var.l() != l() || ps2Var.a() != a()) {
            return false;
        }
        di2 di2Var = new di2();
        dy1 dy1Var = new dy1();
        di2 di2Var2 = new di2();
        dy1 dy1Var2 = new dy1();
        for (int i = 0; i < l(); i++) {
            if (!j(i, di2Var, 0L).equals(ps2Var.j(i, di2Var2, 0L))) {
                return false;
            }
        }
        for (int i2 = 0; i2 < a(); i2++) {
            if (!h(i2, dy1Var, true).equals(ps2Var.h(i2, dy1Var2, true))) {
                return false;
            }
        }
        return true;
    }

    public final Pair f(di2 di2Var, dy1 dy1Var, int i, long j) {
        Pair pairG = g(di2Var, dy1Var, i, j, 0L);
        pairG.getClass();
        return pairG;
    }

    public final Pair g(di2 di2Var, dy1 dy1Var, int i, long j, long j2) {
        int iL = l();
        if (i < 0 || i >= iL) {
            throw new IndexOutOfBoundsException();
        }
        j(i, di2Var, j2);
        if (j == -9223372036854775807L) {
            j = di2Var.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = di2Var.m;
        h(i2, dy1Var, false);
        while (i2 < di2Var.n && dy1Var.e != j) {
            int i3 = i2 + 1;
            if (h(i3, dy1Var, false).e > j) {
                break;
            }
            i2 = i3;
        }
        h(i2, dy1Var, true);
        long jMin = j - dy1Var.e;
        long j3 = dy1Var.d;
        if (j3 != -9223372036854775807L) {
            jMin = Math.min(jMin, j3 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = dy1Var.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public abstract dy1 h(int i, dy1 dy1Var, boolean z);

    public final int hashCode() {
        di2 di2Var = new di2();
        dy1 dy1Var = new dy1();
        int iL = l() + n36.OUR_STORY_SHOW_MY_NAME_FIELD_NUMBER;
        for (int i = 0; i < l(); i++) {
            iL = (iL * 31) + j(i, di2Var, 0L).hashCode();
        }
        int iA = a() + (iL * 31);
        for (int i2 = 0; i2 < a(); i2++) {
            iA = (iA * 31) + h(i2, dy1Var, true).hashCode();
        }
        return iA;
    }

    public dy1 i(Object obj, dy1 dy1Var) {
        return h(d(obj), dy1Var, true);
    }

    public abstract di2 j(int i, di2 di2Var, long j);

    public abstract Object k(int i);

    public abstract int l();

    public int m(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == e(z)) {
                return -1;
            }
            return i - 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == e(z) ? n(z) : i - 1;
        }
        throw new IllegalStateException();
    }

    public int n(boolean z) {
        if (o()) {
            return -1;
        }
        return l() - 1;
    }

    public final boolean o() {
        return l() == 0;
    }
}
