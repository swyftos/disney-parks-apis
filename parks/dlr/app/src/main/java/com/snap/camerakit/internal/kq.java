package com.snap.camerakit.internal;

import android.net.Uri;
import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kq {
    public static final kq F = new kq(new hf5());
    public static final my5 G = new jq();
    public final Integer A;
    public final CharSequence B;
    public final CharSequence C;
    public final CharSequence D;
    public final Bundle E;
    public final CharSequence a;
    public final CharSequence b;
    public final CharSequence c;
    public final CharSequence d;
    public final CharSequence e;
    public final CharSequence f;
    public final CharSequence g;
    public final Uri h;
    public final byte[] i;
    public final Integer j;
    public final Uri k;
    public final Integer l;
    public final Integer m;
    public final Integer n;
    public final Boolean o;
    public final Integer p;
    public final Integer q;
    public final Integer r;
    public final Integer s;
    public final Integer t;
    public final Integer u;
    public final Integer v;
    public final CharSequence w;
    public final CharSequence x;
    public final CharSequence y;
    public final Integer z;

    public kq(hf5 hf5Var) {
        this.a = hf5Var.a;
        this.b = hf5Var.b;
        this.c = hf5Var.c;
        this.d = hf5Var.d;
        this.e = hf5Var.e;
        this.f = hf5Var.f;
        this.g = hf5Var.g;
        this.h = hf5Var.h;
        this.i = hf5Var.i;
        this.j = hf5Var.j;
        this.k = hf5Var.k;
        this.l = hf5Var.l;
        this.m = hf5Var.m;
        this.n = hf5Var.n;
        this.o = hf5Var.o;
        Integer num = hf5Var.p;
        this.p = num;
        this.q = num;
        this.r = hf5Var.q;
        this.s = hf5Var.r;
        this.t = hf5Var.s;
        this.u = hf5Var.t;
        this.v = hf5Var.u;
        this.w = hf5Var.v;
        this.x = hf5Var.w;
        this.y = hf5Var.x;
        this.z = hf5Var.y;
        this.A = hf5Var.z;
        this.B = hf5Var.A;
        this.C = hf5Var.B;
        this.D = hf5Var.C;
        this.E = hf5Var.D;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kq.class == obj.getClass()) {
            kq kqVar = (kq) obj;
            if (up3.p(this.a, kqVar.a) && up3.p(this.b, kqVar.b) && up3.p(this.c, kqVar.c) && up3.p(this.d, kqVar.d) && up3.p(this.e, kqVar.e) && up3.p(this.f, kqVar.f) && up3.p(this.g, kqVar.g) && up3.p(this.h, kqVar.h) && up3.p(null, null) && up3.p(null, null) && Arrays.equals(this.i, kqVar.i) && up3.p(this.j, kqVar.j) && up3.p(this.k, kqVar.k) && up3.p(this.l, kqVar.l) && up3.p(this.m, kqVar.m) && up3.p(this.n, kqVar.n) && up3.p(this.o, kqVar.o) && up3.p(this.q, kqVar.q) && up3.p(this.r, kqVar.r) && up3.p(this.s, kqVar.s) && up3.p(this.t, kqVar.t) && up3.p(this.u, kqVar.u) && up3.p(this.v, kqVar.v) && up3.p(this.w, kqVar.w) && up3.p(this.x, kqVar.x) && up3.p(this.y, kqVar.y) && up3.p(this.z, kqVar.z) && up3.p(this.A, kqVar.A) && up3.p(this.B, kqVar.B) && up3.p(this.C, kqVar.C) && up3.p(this.D, kqVar.D)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, null, null, Integer.valueOf(Arrays.hashCode(this.i)), this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D});
    }
}
