package com.squareup.moshi;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.BufferedSource;
import okio.e0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class m implements Closeable {
    int a;
    int[] b;
    String[] c;
    int[] d;
    boolean e;
    boolean f;

    public static final class a {
        final String[] a;
        final e0 b;

        private a(String[] strArr, e0 e0Var) {
            this.a = strArr;
            this.b = e0Var;
        }

        public static a a(String... strArr) {
            try {
                okio.g[] gVarArr = new okio.g[strArr.length];
                okio.e eVar = new okio.e();
                for (int i = 0; i < strArr.length; i++) {
                    p.S0(eVar, strArr[i]);
                    eVar.readByte();
                    gVarArr[i] = eVar.l0();
                }
                return new a((String[]) strArr.clone(), e0.l(gVarArr));
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }
    }

    public enum b {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    m() {
        this.b = new int[32];
        this.c = new String[32];
        this.d = new int[32];
    }

    public static m Y(BufferedSource bufferedSource) {
        return new o(bufferedSource);
    }

    final j A0(Object obj, Object obj2) {
        if (obj == null) {
            return new j("Expected " + obj2 + " but was null at path " + getPath());
        }
        return new j("Expected " + obj2 + " but was " + obj + ", a " + obj.getClass().getName() + ", at path " + getPath());
    }

    public abstract boolean D() throws IOException;

    public final boolean H() {
        return this.e;
    }

    public abstract boolean K() throws IOException;

    public abstract double O() throws IOException;

    public abstract int P() throws IOException;

    public abstract long Q() throws IOException;

    public abstract <T> T V() throws IOException;

    public abstract String W() throws IOException;

    public abstract void b() throws IOException;

    public abstract b b0() throws IOException;

    public abstract m c0();

    public abstract void d0() throws IOException;

    public final String getPath() {
        return n.a(this.a, this.b, this.c, this.d);
    }

    final void j0(int i) {
        int i2 = this.a;
        int[] iArr = this.b;
        if (i2 == iArr.length) {
            if (i2 == 256) {
                throw new j("Nesting too deep at " + getPath());
            }
            this.b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.c;
            this.c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.d;
            this.d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.b;
        int i3 = this.a;
        this.a = i3 + 1;
        iArr3[i3] = i;
    }

    public abstract int k0(a aVar) throws IOException;

    public abstract void n() throws IOException;

    public abstract int n0(a aVar) throws IOException;

    public final void o0(boolean z) {
        this.f = z;
    }

    public final void p0(boolean z) {
        this.e = z;
    }

    public abstract void q() throws IOException;

    public abstract void r0() throws IOException;

    public abstract void u() throws IOException;

    public abstract void v0() throws IOException;

    public final boolean w() {
        return this.f;
    }

    final k z0(String str) throws k {
        throw new k(str + " at path " + getPath());
    }

    m(m mVar) {
        this.a = mVar.a;
        this.b = (int[]) mVar.b.clone();
        this.c = (String[]) mVar.c.clone();
        this.d = (int[]) mVar.d.clone();
        this.e = mVar.e;
        this.f = mVar.f;
    }
}
