package com.google.protobuf.micro;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class c {
    private final byte[] a;
    private final int b;
    private int c;
    private final OutputStream d = null;

    public static class a extends IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        a() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    private c(byte[] bArr, int i, int i2) {
        this.a = bArr;
        this.c = i;
        this.b = i + i2;
    }

    private void A() throws IOException {
        OutputStream outputStream = this.d;
        if (outputStream == null) {
            throw new a();
        }
        outputStream.write(this.a, 0, this.c);
        this.c = 0;
    }

    public static int b(int i, boolean z) {
        return t(i) + c(z);
    }

    public static int c(boolean z) {
        return 1;
    }

    public static int d(int i, com.google.protobuf.micro.a aVar) {
        return t(i) + e(aVar);
    }

    public static int e(com.google.protobuf.micro.a aVar) {
        return n(aVar.d()) + aVar.d();
    }

    public static int f(int i, double d) {
        return t(i) + g(d);
    }

    public static int g(double d) {
        return 8;
    }

    public static int h(int i, int i2) {
        return t(i) + i(i2);
    }

    public static int i(int i) {
        if (i >= 0) {
            return n(i);
        }
        return 10;
    }

    public static int j(int i, long j) {
        return t(i) + k(j);
    }

    public static int k(long j) {
        return o(j);
    }

    public static int l(int i, e eVar) {
        return t(i) + m(eVar);
    }

    public static int m(e eVar) {
        int serializedSize = eVar.getSerializedSize();
        return n(serializedSize) + serializedSize;
    }

    public static int n(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int o(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int p(int i, int i2) {
        return t(i) + q(i2);
    }

    public static int q(int i) {
        return n(y(i));
    }

    public static int r(int i, String str) {
        return t(i) + s(str);
    }

    public static int s(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            return n(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 not supported.");
        }
    }

    public static int t(int i) {
        return n(f.c(i, 0));
    }

    public static int u(int i, int i2) {
        return t(i) + v(i2);
    }

    public static int v(int i) {
        return n(i);
    }

    public static int w(int i, long j) {
        return t(i) + x(j);
    }

    public static int x(long j) {
        return o(j);
    }

    public static int y(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public static c z(byte[] bArr, int i, int i2) {
        return new c(bArr, i, i2);
    }

    public int B() {
        if (this.d == null) {
            return this.b - this.c;
        }
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array.");
    }

    public void C(int i, boolean z) throws IOException {
        Z(i, 0);
        D(z);
    }

    public void D(boolean z) throws IOException {
        P(z ? 1 : 0);
    }

    public void E(int i, com.google.protobuf.micro.a aVar) throws IOException {
        Z(i, 2);
        F(aVar);
    }

    public void F(com.google.protobuf.micro.a aVar) throws IOException {
        byte[] bArrE = aVar.e();
        T(bArrE.length);
        Q(bArrE);
    }

    public void G(int i, double d) throws IOException {
        Z(i, 1);
        H(d);
    }

    public void H(double d) throws IOException {
        S(Double.doubleToLongBits(d));
    }

    public void I(int i, int i2) throws IOException {
        Z(i, 0);
        J(i2);
    }

    public void J(int i) throws IOException {
        if (i >= 0) {
            T(i);
        } else {
            U(i);
        }
    }

    public void K(int i, long j) throws IOException {
        Z(i, 0);
        L(j);
    }

    public void L(long j) throws IOException {
        U(j);
    }

    public void M(int i, e eVar) throws IOException {
        Z(i, 2);
        N(eVar);
    }

    public void N(e eVar) throws IOException {
        T(eVar.getCachedSize());
        eVar.writeTo(this);
    }

    public void O(byte b) throws IOException {
        if (this.c == this.b) {
            A();
        }
        byte[] bArr = this.a;
        int i = this.c;
        this.c = i + 1;
        bArr[i] = b;
    }

    public void P(int i) throws IOException {
        O((byte) i);
    }

    public void Q(byte[] bArr) throws IOException {
        R(bArr, 0, bArr.length);
    }

    public void R(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.b;
        int i4 = this.c;
        int i5 = i3 - i4;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, this.a, i4, i2);
            this.c += i2;
            return;
        }
        System.arraycopy(bArr, i, this.a, i4, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.c = this.b;
        A();
        if (i7 > this.b) {
            this.d.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, this.a, 0, i7);
            this.c = i7;
        }
    }

    public void S(long j) throws IOException {
        P(((int) j) & 255);
        P(((int) (j >> 8)) & 255);
        P(((int) (j >> 16)) & 255);
        P(((int) (j >> 24)) & 255);
        P(((int) (j >> 32)) & 255);
        P(((int) (j >> 40)) & 255);
        P(((int) (j >> 48)) & 255);
        P(((int) (j >> 56)) & 255);
    }

    public void T(int i) throws IOException {
        while ((i & (-128)) != 0) {
            P((i & 127) | 128);
            i >>>= 7;
        }
        P(i);
    }

    public void U(long j) throws IOException {
        while (((-128) & j) != 0) {
            P((((int) j) & 127) | 128);
            j >>>= 7;
        }
        P((int) j);
    }

    public void V(int i, int i2) throws IOException {
        Z(i, 0);
        W(i2);
    }

    public void W(int i) throws IOException {
        T(y(i));
    }

    public void X(int i, String str) throws IOException {
        Z(i, 2);
        Y(str);
    }

    public void Y(String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        T(bytes.length);
        Q(bytes);
    }

    public void Z(int i, int i2) throws IOException {
        T(f.c(i, i2));
    }

    public void a() {
        if (B() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public void a0(int i, int i2) throws IOException {
        Z(i, 0);
        b0(i2);
    }

    public void b0(int i) throws IOException {
        T(i);
    }

    public void c0(int i, long j) throws IOException {
        Z(i, 0);
        d0(j);
    }

    public void d0(long j) throws IOException {
        U(j);
    }
}
