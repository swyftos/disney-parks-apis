package com.squareup.moshi;

import com.venuenext.vncoredata.utils.Utils;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class s implements Closeable, Flushable {
    String e;
    boolean f;
    boolean g;
    boolean h;
    int a = 0;
    int[] b = new int[32];
    String[] c = new String[32];
    int[] d = new int[32];
    int i = -1;

    s() {
    }

    public static s W(okio.f fVar) {
        return new p(fVar);
    }

    public final void D(int i) {
        this.i = i;
    }

    public abstract s H() throws IOException;

    public final String K() {
        String str = this.e;
        return str != null ? str : Utils.Str.EMPTY_STRING;
    }

    public final boolean O() {
        return this.g;
    }

    public final boolean P() {
        return this.f;
    }

    public abstract s Q(String str) throws IOException;

    public abstract s V() throws IOException;

    final int Y() {
        int i = this.a;
        if (i != 0) {
            return this.b[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public abstract s b() throws IOException;

    public final void b0() throws IOException {
        int iY = Y();
        if (iY != 5 && iY != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        this.h = true;
    }

    final void c0(int i) {
        int[] iArr = this.b;
        int i2 = this.a;
        this.a = i2 + 1;
        iArr[i2] = i;
    }

    final void d0(int i) {
        this.b[this.a - 1] = i;
    }

    public final String getPath() {
        return n.a(this.a, this.b, this.c, this.d);
    }

    public void j0(String str) {
        if (str.isEmpty()) {
            str = null;
        }
        this.e = str;
    }

    public final void k0(boolean z) {
        this.f = z;
    }

    public final int n() {
        int iY = Y();
        if (iY != 5 && iY != 3 && iY != 2 && iY != 1) {
            throw new IllegalStateException("Nesting problem.");
        }
        int i = this.i;
        this.i = this.a;
        return i;
    }

    public final void n0(boolean z) {
        this.g = z;
    }

    public abstract s o0(double d) throws IOException;

    public abstract s p0(long j) throws IOException;

    public abstract s q() throws IOException;

    public abstract s r0(Number number) throws IOException;

    final boolean u() {
        int i = this.a;
        int[] iArr = this.b;
        if (i != iArr.length) {
            return false;
        }
        if (i == 256) {
            throw new j("Nesting too deep at " + getPath() + ": circular reference?");
        }
        this.b = Arrays.copyOf(iArr, iArr.length * 2);
        String[] strArr = this.c;
        this.c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        int[] iArr2 = this.d;
        this.d = Arrays.copyOf(iArr2, iArr2.length * 2);
        if (!(this instanceof r)) {
            return true;
        }
        r rVar = (r) this;
        Object[] objArr = rVar.j;
        rVar.j = Arrays.copyOf(objArr, objArr.length * 2);
        return true;
    }

    public abstract s v0(String str) throws IOException;

    public abstract s w() throws IOException;

    public abstract s z0(boolean z) throws IOException;
}
