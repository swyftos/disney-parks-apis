package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class th4 {
    public static final th4 G = new th4(new s54());
    public static final my5 H = new jq();
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public int F;
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final String i;
    public final jt3 j;
    public final String k;
    public final String l;
    public final int m;
    public final List n;
    public final sv1 o;
    public final long p;
    public final int q;
    public final int r;
    public final float s;
    public final int t;
    public final float u;
    public final byte[] v;
    public final int w;
    public final ke0 x;
    public final int y;
    public final int z;

    public th4(s54 s54Var) {
        this.a = s54Var.a;
        this.b = s54Var.b;
        this.c = up3.A(s54Var.c);
        this.d = s54Var.d;
        this.e = s54Var.e;
        int i = s54Var.f;
        this.f = i;
        int i2 = s54Var.g;
        this.g = i2;
        this.h = i2 != -1 ? i2 : i;
        this.i = s54Var.h;
        this.j = s54Var.i;
        this.k = s54Var.j;
        this.l = s54Var.k;
        this.m = s54Var.l;
        List list = s54Var.m;
        this.n = list == null ? Collections.EMPTY_LIST : list;
        sv1 sv1Var = s54Var.n;
        this.o = sv1Var;
        this.p = s54Var.o;
        this.q = s54Var.p;
        this.r = s54Var.q;
        this.s = s54Var.r;
        int i3 = s54Var.s;
        this.t = i3 == -1 ? 0 : i3;
        float f = s54Var.t;
        this.u = f == -1.0f ? 1.0f : f;
        this.v = s54Var.u;
        this.w = s54Var.v;
        this.x = s54Var.w;
        this.y = s54Var.x;
        this.z = s54Var.y;
        this.A = s54Var.z;
        int i4 = s54Var.A;
        this.B = i4 == -1 ? 0 : i4;
        int i5 = s54Var.B;
        this.C = i5 != -1 ? i5 : 0;
        this.D = s54Var.C;
        int i6 = s54Var.D;
        if (i6 != 0 || sv1Var == null) {
            this.E = i6;
        } else {
            this.E = 1;
        }
    }

    public final int a() {
        int i;
        int i2 = this.q;
        if (i2 == -1 || (i = this.r) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public final boolean b(th4 th4Var) {
        if (this.n.size() != th4Var.n.size()) {
            return false;
        }
        for (int i = 0; i < this.n.size(); i++) {
            if (!Arrays.equals((byte[]) this.n.get(i), (byte[]) th4Var.n.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj != null && th4.class == obj.getClass()) {
            th4 th4Var = (th4) obj;
            int i2 = this.F;
            if ((i2 == 0 || (i = th4Var.F) == 0 || i2 == i) && this.d == th4Var.d && this.e == th4Var.e && this.f == th4Var.f && this.g == th4Var.g && this.m == th4Var.m && this.p == th4Var.p && this.q == th4Var.q && this.r == th4Var.r && this.t == th4Var.t && this.w == th4Var.w && this.y == th4Var.y && this.z == th4Var.z && this.A == th4Var.A && this.B == th4Var.B && this.C == th4Var.C && this.D == th4Var.D && this.E == th4Var.E && Float.compare(this.s, th4Var.s) == 0 && Float.compare(this.u, th4Var.u) == 0 && up3.p(this.a, th4Var.a) && up3.p(this.b, th4Var.b) && up3.p(this.i, th4Var.i) && up3.p(this.k, th4Var.k) && up3.p(this.l, th4Var.l) && up3.p(this.c, th4Var.c) && Arrays.equals(this.v, th4Var.v) && up3.p(this.j, th4Var.j) && up3.p(this.x, th4Var.x) && up3.p(this.o, th4Var.o) && b(th4Var)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.F == 0) {
            String str = this.a;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER) * 31;
            String str2 = this.b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.c;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31;
            String str4 = this.i;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            jt3 jt3Var = this.j;
            int iHashCode5 = (iHashCode4 + (jt3Var == null ? 0 : Arrays.hashCode(jt3Var.a))) * 31;
            String str5 = this.k;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.l;
            this.F = ((((((((((((((((Float.floatToIntBits(this.u) + ((((Float.floatToIntBits(this.s) + ((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.m) * 31) + ((int) this.p)) * 31) + this.q) * 31) + this.r) * 31)) * 31) + this.t) * 31)) * 31) + this.w) * 31) + this.y) * 31) + this.z) * 31) + this.A) * 31) + this.B) * 31) + this.C) * 31) + this.D) * 31) + this.E;
        }
        return this.F;
    }

    public final String toString() {
        return "Format(" + this.a + ", " + this.b + ", " + this.k + ", " + this.l + ", " + this.i + ", " + this.h + ", " + this.c + ", [" + this.q + ", " + this.r + ", " + this.s + "], [" + this.y + ", " + this.z + "])";
    }
}
