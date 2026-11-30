package com.squareup.moshi;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public abstract class o implements Closeable, Flushable {
    String e;
    boolean f;
    boolean g;
    boolean h;
    int a = 0;
    int[] b = new int[32];
    String[] c = new String[32];
    int[] d = new int[32];
    int i = -1;

    o() {
    }

    public static o M(okio.f fVar) {
        return new l(fVar);
    }

    public final boolean A() {
        return this.f;
    }

    public abstract o B(String str) throws IOException;

    public abstract o F() throws IOException;

    final int O() {
        int i = this.a;
        if (i != 0) {
            return this.b[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void S() throws IOException {
        int iO = O();
        if (iO != 5 && iO != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        this.h = true;
    }

    final void T(int i) {
        int[] iArr = this.b;
        int i2 = this.a;
        this.a = i2 + 1;
        iArr[i2] = i;
    }

    final void V(int i) {
        this.b[this.a - 1] = i;
    }

    public void W(String str) {
        if (str.isEmpty()) {
            str = null;
        }
        this.e = str;
    }

    public final void X(boolean z) {
        this.f = z;
    }

    public final void Y(boolean z) {
        this.g = z;
    }

    public abstract o a() throws IOException;

    public abstract o a0(double d) throws IOException;

    public final int b() {
        int iO = O();
        if (iO != 5 && iO != 3 && iO != 2 && iO != 1) {
            throw new IllegalStateException("Nesting problem.");
        }
        int i = this.i;
        this.i = this.a;
        return i;
    }

    public abstract o f() throws IOException;

    public abstract o f0(long j) throws IOException;

    public final String getPath() {
        return j.a(this.a, this.b, this.c, this.d);
    }

    final boolean i() {
        int i = this.a;
        int[] iArr = this.b;
        if (i != iArr.length) {
            return false;
        }
        if (i == 256) {
            throw new f("Nesting too deep at " + getPath() + ": circular reference?");
        }
        this.b = Arrays.copyOf(iArr, iArr.length * 2);
        String[] strArr = this.c;
        this.c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        int[] iArr2 = this.d;
        this.d = Arrays.copyOf(iArr2, iArr2.length * 2);
        if (!(this instanceof n)) {
            return true;
        }
        n nVar = (n) this;
        Object[] objArr = nVar.j;
        nVar.j = Arrays.copyOf(objArr, objArr.length * 2);
        return true;
    }

    public abstract o i0(Number number) throws IOException;

    public abstract o j0(String str) throws IOException;

    public abstract o k() throws IOException;

    public final void l(int i) {
        this.i = i;
    }

    public abstract o l0(boolean z) throws IOException;

    public abstract o q() throws IOException;

    public final String s() {
        String str = this.e;
        return str != null ? str : "";
    }

    public final boolean y() {
        return this.g;
    }
}
