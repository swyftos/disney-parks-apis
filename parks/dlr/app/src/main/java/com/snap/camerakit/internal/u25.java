package com.snap.camerakit.internal;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class u25 implements fw1 {
    public es0 b;
    public es0 c;
    public es0 d;
    public es0 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public u25() {
        ByteBuffer byteBuffer = fw1.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        es0 es0Var = es0.e;
        this.d = es0Var;
        this.e = es0Var;
        this.b = es0Var;
        this.c = es0Var;
    }

    @Override // com.snap.camerakit.internal.fw1
    public final es0 a(es0 es0Var) {
        this.d = es0Var;
        this.e = d(es0Var);
        return d() ? this.e : es0.e;
    }

    @Override // com.snap.camerakit.internal.fw1
    public final void b() {
        this.h = true;
        f();
    }

    @Override // com.snap.camerakit.internal.fw1
    public boolean c() {
        return this.h && this.g == fw1.a;
    }

    public abstract es0 d(es0 es0Var);

    @Override // com.snap.camerakit.internal.fw1
    public boolean d() {
        return this.e != es0.e;
    }

    public void e() {
    }

    public void f() {
    }

    @Override // com.snap.camerakit.internal.fw1
    public final void flush() {
        this.g = fw1.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        e();
    }

    public void g() {
    }

    @Override // com.snap.camerakit.internal.fw1
    public final void reset() {
        flush();
        this.f = fw1.a;
        es0 es0Var = es0.e;
        this.d = es0Var;
        this.e = es0Var;
        this.b = es0Var;
        this.c = es0Var;
        g();
    }

    public final ByteBuffer c(int i) {
        if (this.f.capacity() < i) {
            this.f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        ByteBuffer byteBuffer = this.f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override // com.snap.camerakit.internal.fw1
    public ByteBuffer a() {
        ByteBuffer byteBuffer = this.g;
        this.g = fw1.a;
        return byteBuffer;
    }
}
