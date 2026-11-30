package n6;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class y0 extends f6.n {
    private int i;
    private int j;
    private boolean k;
    private int l;
    private byte[] m = h6.q0.f;
    private int n;
    private long o;

    @Override // f6.l
    public long c(long j) {
        return Math.max(0L, j - h6.q0.i1(this.j + this.i, this.b.a));
    }

    @Override // f6.n
    public f6.l.a e(f6.l.a aVar) throws f6.l.c {
        if (!h6.q0.J0(aVar.c)) {
            throw new f6.l.c(aVar);
        }
        this.k = true;
        return (this.i == 0 && this.j == 0) ? f6.l.a.e : aVar;
    }

    @Override // f6.n
    protected void f() {
        if (this.k) {
            this.k = false;
            int i = this.j;
            int i2 = this.b.d;
            this.m = new byte[i * i2];
            this.l = this.i * i2;
        }
        this.n = 0;
    }

    @Override // f6.n, f6.l
    public ByteBuffer getOutput() {
        int i;
        if (super.isEnded() && (i = this.n) > 0) {
            j(i).put(this.m, 0, this.n).flip();
            this.n = 0;
        }
        return super.getOutput();
    }

    @Override // f6.n
    protected void h() {
        if (this.k) {
            int i = this.n;
            if (i > 0) {
                this.o += (long) (i / this.b.d);
            }
            this.n = 0;
        }
    }

    @Override // f6.n
    protected void i() {
        this.m = h6.q0.f;
    }

    @Override // f6.n, f6.l
    public boolean isEnded() {
        return super.isEnded() && this.n == 0;
    }

    public long k() {
        return this.o;
    }

    public void l() {
        this.o = 0L;
    }

    public void m(int i, int i2) {
        this.i = i;
        this.j = i2;
    }

    @Override // f6.l
    public void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (i == 0) {
            return;
        }
        int iMin = Math.min(i, this.l);
        this.o += (long) (iMin / this.b.d);
        this.l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.l > 0) {
            return;
        }
        int i2 = i - iMin;
        int length = (this.n + i2) - this.m.length;
        ByteBuffer byteBufferJ = j(length);
        int iO = h6.q0.o(length, 0, this.n);
        byteBufferJ.put(this.m, 0, iO);
        int iO2 = h6.q0.o(length - iO, 0, i2);
        byteBuffer.limit(byteBuffer.position() + iO2);
        byteBufferJ.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i3 = i2 - iO2;
        int i4 = this.n - iO;
        this.n = i4;
        byte[] bArr = this.m;
        System.arraycopy(bArr, iO, bArr, 0, i4);
        byteBuffer.get(this.m, this.n, i3);
        this.n += i3;
        byteBufferJ.flip();
    }
}
