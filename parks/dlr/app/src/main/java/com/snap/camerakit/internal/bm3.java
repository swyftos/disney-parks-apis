package com.snap.camerakit.internal;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bm3 extends fs0 {
    public long h;
    public int i;
    public int j;

    public bm3() {
        super(2);
        this.j = 32;
    }

    @Override // com.snap.camerakit.internal.fs0
    public final void b() {
        super.b();
        this.i = 0;
    }

    public final boolean d(fs0 fs0Var) {
        ByteBuffer byteBuffer;
        if (fs0Var.a(1073741824)) {
            throw new IllegalArgumentException();
        }
        if (fs0Var.a(268435456)) {
            throw new IllegalArgumentException();
        }
        if (fs0Var.a(4)) {
            throw new IllegalArgumentException();
        }
        int i = this.i;
        if (i > 0) {
            if (i >= this.j || fs0Var.a(IntCompanionObject.MIN_VALUE) != a(IntCompanionObject.MIN_VALUE)) {
                return false;
            }
            ByteBuffer byteBuffer2 = fs0Var.c;
            if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i2 = this.i;
        this.i = i2 + 1;
        if (i2 == 0) {
            this.e = fs0Var.e;
            if (fs0Var.a(1)) {
                this.a = 1;
            }
        }
        if (fs0Var.a(IntCompanionObject.MIN_VALUE)) {
            this.a = IntCompanionObject.MIN_VALUE;
        }
        ByteBuffer byteBuffer3 = fs0Var.c;
        if (byteBuffer3 != null) {
            c(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.h = fs0Var.e;
        return true;
    }
}
