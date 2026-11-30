package com.squareup.moshi;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.BufferedSource;
import okio.e0;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public abstract class i implements Closeable {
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
                    l.w0(eVar, strArr[i]);
                    eVar.readByte();
                    gVarArr[i] = eVar.g0();
                }
                return new a((String[]) strArr.clone(), e0.m(gVarArr));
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

    i() {
        this.b = new int[32];
        this.c = new String[32];
        this.d = new int[32];
    }

    public static i O(BufferedSource bufferedSource) {
        return new k(bufferedSource);
    }

    public abstract int A() throws IOException;

    public abstract long B() throws IOException;

    public abstract <T> T F() throws IOException;

    public abstract String M() throws IOException;

    public abstract b S() throws IOException;

    public abstract i T();

    public abstract void V() throws IOException;

    final void W(int i) {
        int i2 = this.a;
        int[] iArr = this.b;
        if (i2 == iArr.length) {
            if (i2 == 256) {
                throw new f("Nesting too deep at " + getPath());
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

    public abstract int X(a aVar) throws IOException;

    public abstract int Y(a aVar) throws IOException;

    public abstract void a() throws IOException;

    public final void a0(boolean z) {
        this.f = z;
    }

    public abstract void b() throws IOException;

    public abstract void f() throws IOException;

    public final void f0(boolean z) {
        this.e = z;
    }

    public final String getPath() {
        return j.a(this.a, this.b, this.c, this.d);
    }

    public abstract void i() throws IOException;

    public abstract void i0() throws IOException;

    public abstract void j0() throws IOException;

    public final boolean k() {
        return this.f;
    }

    public abstract boolean l() throws IOException;

    final g l0(String str) throws g {
        throw new g(str + " at path " + getPath());
    }

    final f m0(Object obj, Object obj2) {
        if (obj == null) {
            return new f("Expected " + obj2 + " but was null at path " + getPath());
        }
        return new f("Expected " + obj2 + " but was " + obj + ", a " + obj.getClass().getName() + ", at path " + getPath());
    }

    public final boolean q() {
        return this.e;
    }

    public abstract boolean s() throws IOException;

    public abstract double y() throws IOException;

    i(i iVar) {
        this.a = iVar.a;
        this.b = (int[]) iVar.b.clone();
        this.c = (String[]) iVar.c.clone();
        this.d = (int[]) iVar.d.clone();
        this.e = iVar.e;
        this.f = iVar.f;
    }
}
