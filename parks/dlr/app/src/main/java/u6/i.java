package u6;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class i extends k6.f {
    private long j;
    private int k;
    private int l;

    public i() {
        super(2);
        this.l = 32;
    }

    private boolean u(k6.f fVar) {
        ByteBuffer byteBuffer;
        if (!y()) {
            return true;
        }
        if (this.k >= this.l) {
            return false;
        }
        ByteBuffer byteBuffer2 = fVar.d;
        return byteBuffer2 == null || (byteBuffer = this.d) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    @Override // k6.f, k6.a
    public void c() {
        super.c();
        this.k = 0;
    }

    public boolean t(k6.f fVar) {
        com.google.common.base.s.d(!fVar.q());
        com.google.common.base.s.d(!fVar.e());
        com.google.common.base.s.d(!fVar.f());
        if (!u(fVar)) {
            return false;
        }
        int i = this.k;
        this.k = i + 1;
        if (i == 0) {
            this.f = fVar.f;
            if (fVar.h()) {
                k(1);
            }
        }
        ByteBuffer byteBuffer = fVar.d;
        if (byteBuffer != null) {
            o(byteBuffer.remaining());
            this.d.put(byteBuffer);
        }
        this.j = fVar.f;
        return true;
    }

    public long v() {
        return this.f;
    }

    public long w() {
        return this.j;
    }

    public int x() {
        return this.k;
    }

    public boolean y() {
        return this.k > 0;
    }

    public void z(int i) {
        com.google.common.base.s.d(i > 0);
        this.l = i;
    }
}
