package com.snap.camerakit.internal;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cs4 implements fw1 {
    public int b;
    public float c = 1.0f;
    public float d = 1.0f;
    public es0 e;
    public es0 f;
    public es0 g;
    public es0 h;
    public boolean i;
    public di4 j;
    public ByteBuffer k;
    public ShortBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    public cs4() {
        es0 es0Var = es0.e;
        this.e = es0Var;
        this.f = es0Var;
        this.g = es0Var;
        this.h = es0Var;
        ByteBuffer byteBuffer = fw1.a;
        this.k = byteBuffer;
        this.l = byteBuffer.asShortBuffer();
        this.m = byteBuffer;
        this.b = -1;
    }

    @Override // com.snap.camerakit.internal.fw1
    public final es0 a(es0 es0Var) throws bc1 {
        if (es0Var.c != 2) {
            throw new bc1(es0Var);
        }
        int i = this.b;
        if (i == -1) {
            i = es0Var.a;
        }
        this.e = es0Var;
        es0 es0Var2 = new es0(i, es0Var.b, 2);
        this.f = es0Var2;
        this.i = true;
        return es0Var2;
    }

    @Override // com.snap.camerakit.internal.fw1
    public final void b() {
        int i;
        di4 di4Var = this.j;
        if (di4Var != null) {
            int i2 = di4Var.k;
            float f = di4Var.c;
            float f2 = di4Var.d;
            int i3 = di4Var.m + ((int) ((((i2 / (f / f2)) + di4Var.o) / (di4Var.e * f2)) + 0.5f));
            di4Var.j = di4Var.e(di4Var.j, i2, (di4Var.h * 2) + i2);
            int i4 = 0;
            while (true) {
                i = di4Var.h * 2;
                int i5 = di4Var.b;
                if (i4 >= i * i5) {
                    break;
                }
                di4Var.j[(i5 * i2) + i4] = 0;
                i4++;
            }
            di4Var.k = i + di4Var.k;
            di4Var.b();
            if (di4Var.m > i3) {
                di4Var.m = i3;
            }
            di4Var.k = 0;
            di4Var.r = 0;
            di4Var.o = 0;
        }
        this.p = true;
    }

    @Override // com.snap.camerakit.internal.fw1
    public final boolean c() {
        if (!this.p) {
            return false;
        }
        di4 di4Var = this.j;
        return di4Var == null || (di4Var.m * di4Var.b) * 2 == 0;
    }

    @Override // com.snap.camerakit.internal.fw1
    public final boolean d() {
        if (this.f.a != -1) {
            return Math.abs(this.c - 1.0f) >= 1.0E-4f || Math.abs(this.d - 1.0f) >= 1.0E-4f || this.f.a != this.e.a;
        }
        return false;
    }

    @Override // com.snap.camerakit.internal.fw1
    public final void flush() {
        if (d()) {
            es0 es0Var = this.e;
            this.g = es0Var;
            es0 es0Var2 = this.f;
            this.h = es0Var2;
            if (this.i) {
                this.j = new di4(es0Var.a, es0Var.b, this.c, this.d, es0Var2.a);
            } else {
                di4 di4Var = this.j;
                if (di4Var != null) {
                    di4Var.k = 0;
                    di4Var.m = 0;
                    di4Var.o = 0;
                    di4Var.p = 0;
                    di4Var.q = 0;
                    di4Var.r = 0;
                    di4Var.s = 0;
                    di4Var.t = 0;
                    di4Var.u = 0;
                    di4Var.v = 0;
                }
            }
        }
        this.m = fw1.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override // com.snap.camerakit.internal.fw1
    public final void reset() {
        this.c = 1.0f;
        this.d = 1.0f;
        es0 es0Var = es0.e;
        this.e = es0Var;
        this.f = es0Var;
        this.g = es0Var;
        this.h = es0Var;
        ByteBuffer byteBuffer = fw1.a;
        this.k = byteBuffer;
        this.l = byteBuffer.asShortBuffer();
        this.m = byteBuffer;
        this.b = -1;
        this.i = false;
        this.j = null;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override // com.snap.camerakit.internal.fw1
    public final ByteBuffer a() {
        int i;
        di4 di4Var = this.j;
        if (di4Var != null && (i = di4Var.m * di4Var.b * 2) > 0) {
            if (this.k.capacity() < i) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
                this.k = byteBufferOrder;
                this.l = byteBufferOrder.asShortBuffer();
            } else {
                this.k.clear();
                this.l.clear();
            }
            ShortBuffer shortBuffer = this.l;
            int iMin = Math.min(shortBuffer.remaining() / di4Var.b, di4Var.m);
            shortBuffer.put(di4Var.l, 0, di4Var.b * iMin);
            int i2 = di4Var.m - iMin;
            di4Var.m = i2;
            short[] sArr = di4Var.l;
            int i3 = di4Var.b;
            System.arraycopy(sArr, iMin * i3, sArr, 0, i2 * i3);
            this.o += (long) i;
            this.k.limit(i);
            this.m = this.k;
        }
        ByteBuffer byteBuffer = this.m;
        this.m = fw1.a;
        return byteBuffer;
    }

    @Override // com.snap.camerakit.internal.fw1
    public final void b(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            di4 di4Var = this.j;
            di4Var.getClass();
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.n += (long) iRemaining;
            int iRemaining2 = shortBufferAsShortBuffer.remaining();
            int i = di4Var.b;
            int i2 = iRemaining2 / i;
            short[] sArrE = di4Var.e(di4Var.j, di4Var.k, i2);
            di4Var.j = sArrE;
            shortBufferAsShortBuffer.get(sArrE, di4Var.k * di4Var.b, ((i * i2) * 2) / 2);
            di4Var.k += i2;
            di4Var.b();
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }
}
