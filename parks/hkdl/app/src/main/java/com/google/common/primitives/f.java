package com.google.common.primitives;

import com.google.common.base.p;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class f implements Serializable {
    private static final f d = new f(new int[0]);
    private final int[] a;
    private final transient int b;
    private final int c;

    private f(int[] iArr) {
        this(iArr, 0, iArr.length);
    }

    public static f a(int[] iArr) {
        return iArr.length == 0 ? d : new f(Arrays.copyOf(iArr, iArr.length));
    }

    private boolean d() {
        return this.b > 0 || this.c < this.a.length;
    }

    public static f f() {
        return d;
    }

    public int b(int i) {
        p.q(i, e());
        return this.a[this.b + i];
    }

    public boolean c() {
        return this.c == this.b;
    }

    public int e() {
        return this.c - this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (e() != fVar.e()) {
            return false;
        }
        for (int i = 0; i < e(); i++) {
            if (b(i) != fVar.b(i)) {
                return false;
            }
        }
        return true;
    }

    public int[] g() {
        return Arrays.copyOfRange(this.a, this.b, this.c);
    }

    public f h() {
        return d() ? new f(g()) : this;
    }

    public int hashCode() {
        int iK = 1;
        for (int i = this.b; i < this.c; i++) {
            iK = (iK * 31) + g.k(this.a[i]);
        }
        return iK;
    }

    Object readResolve() {
        return c() ? d : this;
    }

    public String toString() {
        if (c()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(e() * 5);
        sb.append('[');
        sb.append(this.a[this.b]);
        int i = this.b;
        while (true) {
            i++;
            if (i >= this.c) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(this.a[i]);
        }
    }

    Object writeReplace() {
        return h();
    }

    private f(int[] iArr, int i, int i2) {
        this.a = iArr;
        this.b = i;
        this.c = i2;
    }
}
