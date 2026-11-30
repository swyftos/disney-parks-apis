package q6;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class i extends e6.f {
    private long j;
    private int k;
    private int l;

    public i() {
        super(2);
        this.l = 32;
    }

    private boolean y(e6.f fVar) {
        ByteBuffer byteBuffer;
        if (!C()) {
            return true;
        }
        if (this.k >= this.l) {
            return false;
        }
        ByteBuffer byteBuffer2 = fVar.d;
        return byteBuffer2 == null || (byteBuffer = ((e6.f) this).d) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    public long A() {
        return this.j;
    }

    public int B() {
        return this.k;
    }

    public boolean C() {
        return this.k > 0;
    }

    public void D(int i) {
        com.google.common.base.p.d(i > 0);
        this.l = i;
    }

    public void g() {
        super.g();
        this.k = 0;
    }

    public boolean x(e6.f fVar) {
        com.google.common.base.p.d(!fVar.u());
        com.google.common.base.p.d(!fVar.j());
        com.google.common.base.p.d(!fVar.l());
        if (!y(fVar)) {
            return false;
        }
        int i = this.k;
        this.k = i + 1;
        if (i == 0) {
            ((e6.f) this).f = fVar.f;
            if (fVar.n()) {
                q(1);
            }
        }
        ByteBuffer byteBuffer = fVar.d;
        if (byteBuffer != null) {
            s(byteBuffer.remaining());
            ((e6.f) this).d.put(byteBuffer);
        }
        this.j = fVar.f;
        return true;
    }

    public long z() {
        return ((e6.f) this).f;
    }
}
