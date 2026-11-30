package n6;

import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import com.assaabloy.seos.access.apdu.ApduCommand;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class w0 extends f6.n {
    private final float i;
    private final short j;
    private final int k;
    private final long l;
    private final long m;
    private int n;
    private boolean o;
    private int p;
    private long q;
    private int r;
    private byte[] s;
    private int t;
    private int u;
    private byte[] v;

    public w0() {
        this(100000L, 0.2f, 2000000L, 10, (short) 1024);
    }

    private static void A(byte[] bArr, int i, int i2) {
        if (i2 >= 32767) {
            bArr[i] = -1;
            bArr[i + 1] = 127;
        } else if (i2 <= -32768) {
            bArr[i] = 0;
            bArr[i + 1] = -128;
        } else {
            bArr[i] = (byte) (i2 & ApduCommand.APDU_DATA_MAX_LENGTH);
            bArr[i + 1] = (byte) (i2 >> 8);
        }
    }

    private void C(ByteBuffer byteBuffer) {
        int length;
        int i;
        com.google.common.base.s.y(this.t < this.s.length);
        int iLimit = byteBuffer.limit();
        int iR = r(byteBuffer);
        int iPosition = iR - byteBuffer.position();
        int i2 = this.t;
        int i3 = this.u;
        int i4 = i2 + i3;
        byte[] bArr = this.s;
        if (i4 < bArr.length) {
            length = bArr.length - (i3 + i2);
            i = i2 + i3;
        } else {
            int length2 = i3 - (bArr.length - i2);
            length = i2 - length2;
            i = length2;
        }
        boolean z = iR < iLimit;
        int iMin = Math.min(iPosition, length);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.s, i, iMin);
        int i5 = this.u + iMin;
        this.u = i5;
        com.google.common.base.s.y(i5 <= this.s.length);
        boolean z2 = z && iPosition < length;
        x(z2);
        if (z2) {
            this.p = 0;
            this.r = 0;
        }
        byteBuffer.limit(iLimit);
    }

    private static int D(byte b, byte b2) {
        return (b << 8) | (b2 & 255);
    }

    private int k(float f) {
        return l((int) f);
    }

    private int l(int i) {
        int i2 = this.n;
        return (i / i2) * i2;
    }

    private int m(int i, int i2) {
        int i3 = this.k;
        return i3 + ((((100 - i3) * (i * ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT)) / i2) / ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT);
    }

    private int n(int i, int i2) {
        return (((this.k - 100) * ((i * ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT) / i2)) / ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT) + 100;
    }

    private int o(int i) {
        int iP = ((p(this.m) - this.r) * this.n) - (this.s.length / 2);
        com.google.common.base.s.y(iP >= 0);
        return k(Math.min((i * this.i) + 0.5f, iP));
    }

    private int p(long j) {
        return (int) ((j * ((long) this.b.a)) / 1000000);
    }

    private int q(ByteBuffer byteBuffer) {
        for (int iLimit = byteBuffer.limit() - 1; iLimit >= byteBuffer.position(); iLimit -= 2) {
            if (t(byteBuffer.get(iLimit), byteBuffer.get(iLimit - 1))) {
                int i = this.n;
                return ((iLimit / i) * i) + i;
            }
        }
        return byteBuffer.position();
    }

    private int r(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position() + 1; iPosition < byteBuffer.limit(); iPosition += 2) {
            if (t(byteBuffer.get(iPosition), byteBuffer.get(iPosition - 1))) {
                int i = this.n;
                return i * (iPosition / i);
            }
        }
        return byteBuffer.limit();
    }

    private boolean t(byte b, byte b2) {
        return Math.abs(D(b, b2)) > this.j;
    }

    private void u(byte[] bArr, int i, int i2) {
        if (i2 == 3) {
            return;
        }
        for (int i3 = 0; i3 < i; i3 += 2) {
            A(bArr, i3, (D(bArr[i3 + 1], bArr[i3]) * (i2 == 0 ? n(i3, i - 1) : i2 == 2 ? m(i3, i - 1) : this.k)) / 100);
        }
    }

    private void v(ByteBuffer byteBuffer) {
        j(byteBuffer.remaining()).put(byteBuffer).flip();
    }

    private void w(byte[] bArr, int i, int i2) {
        com.google.common.base.s.g(i % this.n == 0, "byteOutput size is not aligned to frame size %s", i);
        u(bArr, i, i2);
        j(i).put(bArr, 0, i).flip();
    }

    private void x(boolean z) {
        int length;
        int iO;
        int i = this.u;
        byte[] bArr = this.s;
        if (i == bArr.length || z) {
            if (this.r == 0) {
                if (z) {
                    y(i, 3);
                    length = i;
                } else {
                    com.google.common.base.s.y(i >= bArr.length / 2);
                    length = this.s.length / 2;
                    y(length, 0);
                }
                iO = length;
            } else if (z) {
                int length2 = i - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iO2 = o(length2) + (this.s.length / 2);
                y(iO2, 2);
                iO = iO2;
                length = length3;
            } else {
                length = i - (bArr.length / 2);
                iO = o(length);
                y(iO, 1);
            }
            com.google.common.base.s.B(length % this.n == 0, "bytesConsumed is not aligned to frame size: %s", length);
            com.google.common.base.s.y(i >= iO);
            this.u -= length;
            int i2 = this.t + length;
            this.t = i2;
            this.t = i2 % this.s.length;
            int i3 = this.r;
            int i4 = this.n;
            this.r = i3 + (iO / i4);
            this.q += (long) ((length - iO) / i4);
        }
    }

    private void y(int i, int i2) {
        if (i == 0) {
            return;
        }
        com.google.common.base.s.d(this.u >= i);
        if (i2 == 2) {
            int i3 = this.t;
            int i4 = this.u;
            int i5 = i3 + i4;
            byte[] bArr = this.s;
            if (i5 <= bArr.length) {
                System.arraycopy(bArr, (i3 + i4) - i, this.v, 0, i);
            } else {
                int length = i4 - (bArr.length - i3);
                if (length >= i) {
                    System.arraycopy(bArr, length - i, this.v, 0, i);
                } else {
                    int i10 = i - length;
                    System.arraycopy(bArr, bArr.length - i10, this.v, 0, i10);
                    System.arraycopy(this.s, 0, this.v, i10, length);
                }
            }
        } else {
            int i11 = this.t;
            int i12 = i11 + i;
            byte[] bArr2 = this.s;
            if (i12 <= bArr2.length) {
                System.arraycopy(bArr2, i11, this.v, 0, i);
            } else {
                int length2 = bArr2.length - i11;
                System.arraycopy(bArr2, i11, this.v, 0, length2);
                System.arraycopy(this.s, 0, this.v, length2, i - length2);
            }
        }
        com.google.common.base.s.g(i % this.n == 0, "sizeToOutput is not aligned to frame size: %s", i);
        com.google.common.base.s.y(this.t < this.s.length);
        w(this.v, i, i2);
    }

    private void z(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.s.length));
        int iQ = q(byteBuffer);
        if (iQ == byteBuffer.position()) {
            this.p = 1;
        } else {
            byteBuffer.limit(Math.min(iQ, byteBuffer.capacity()));
            v(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    public void B(boolean z) {
        this.o = z;
    }

    @Override // f6.n
    protected f6.l.a e(f6.l.a aVar) throws f6.l.c {
        if (aVar.c == 2) {
            return aVar.a == -1 ? f6.l.a.e : aVar;
        }
        throw new f6.l.c(aVar);
    }

    @Override // f6.n
    public void f() {
        if (isActive()) {
            this.n = this.b.b * 2;
            int iL = l(p(this.l) / 2) * 2;
            if (this.s.length != iL) {
                this.s = new byte[iL];
                this.v = new byte[iL];
            }
        }
        this.p = 0;
        this.q = 0L;
        this.r = 0;
        this.t = 0;
        this.u = 0;
    }

    @Override // f6.n
    public void h() {
        if (this.u > 0) {
            x(true);
            this.r = 0;
        }
    }

    @Override // f6.n
    public void i() {
        this.o = false;
        byte[] bArr = h6.q0.f;
        this.s = bArr;
        this.v = bArr;
    }

    @Override // f6.n, f6.l
    public boolean isActive() {
        return super.isActive() && this.o;
    }

    @Override // f6.l
    public void queueInput(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !d()) {
            int i = this.p;
            if (i == 0) {
                z(byteBuffer);
            } else {
                if (i != 1) {
                    throw new IllegalStateException();
                }
                C(byteBuffer);
            }
        }
    }

    public long s() {
        return this.q;
    }

    public w0(long j, float f, long j2, int i, short s) {
        boolean z = false;
        this.r = 0;
        this.t = 0;
        this.u = 0;
        if (f >= 0.0f && f <= 1.0f) {
            z = true;
        }
        com.google.common.base.s.d(z);
        this.l = j;
        this.i = f;
        this.m = j2;
        this.k = i;
        this.j = s;
        byte[] bArr = h6.q0.f;
        this.s = bArr;
        this.v = bArr;
    }
}
