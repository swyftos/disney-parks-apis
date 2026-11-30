package com.snap.camerakit.internal;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class fs0 extends j84 {
    public final b54 b = new b54();
    public ByteBuffer c;
    public boolean d;
    public long e;
    public ByteBuffer f;
    public final int g;

    static {
        n26.a("goog.exo.decoder");
    }

    public fs0(int i) {
        this.g = i;
    }

    public void b() {
        this.a = 0;
        ByteBuffer byteBuffer = this.c;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.d = false;
    }

    public final void c(int i) {
        ByteBuffer byteBufferAllocateDirect;
        ByteBuffer byteBufferAllocateDirect2;
        ByteBuffer byteBuffer = this.c;
        if (byteBuffer == null) {
            int i2 = this.g;
            if (i2 == 1) {
                byteBufferAllocateDirect2 = ByteBuffer.allocate(i);
            } else {
                if (i2 != 2) {
                    throw new vh0(byteBuffer != null ? byteBuffer.capacity() : 0, i);
                }
                byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(i);
            }
            this.c = byteBufferAllocateDirect2;
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i3 = i + iPosition;
        if (iCapacity >= i3) {
            this.c = byteBuffer;
            return;
        }
        int i4 = this.g;
        if (i4 == 1) {
            byteBufferAllocateDirect = ByteBuffer.allocate(i3);
        } else {
            if (i4 != 2) {
                ByteBuffer byteBuffer2 = this.c;
                throw new vh0(byteBuffer2 != null ? byteBuffer2.capacity() : 0, i3);
            }
            byteBufferAllocateDirect = ByteBuffer.allocateDirect(i3);
        }
        byteBufferAllocateDirect.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferAllocateDirect.put(byteBuffer);
        }
        this.c = byteBufferAllocateDirect;
    }
}
