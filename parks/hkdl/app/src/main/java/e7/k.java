package e7;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class k implements r {
    private final x5.h b;
    private final long c;
    private long d;
    private int f;
    private int g;
    private byte[] e = new byte[65536];
    private final byte[] a = new byte[4096];

    static {
        x5.s.a("media3.extractor");
    }

    public k(x5.h hVar, long j, long j2) {
        this.b = hVar;
        this.d = j;
        this.c = j2;
    }

    private void k(int i) {
        if (i != -1) {
            this.d += (long) i;
        }
    }

    private void q(int i) {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (i2 > bArr.length) {
            this.e = Arrays.copyOf(this.e, z5.t0.o(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    private int r(byte[] bArr, int i, int i2) {
        int i3 = this.g;
        if (i3 == 0) {
            return 0;
        }
        int iMin = Math.min(i3, i2);
        System.arraycopy(this.e, 0, bArr, i, iMin);
        u(iMin);
        return iMin;
    }

    private int s(byte[] bArr, int i, int i2, int i3, boolean z) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i4 = this.b.read(bArr, i + i3, i2 - i3);
        if (i4 != -1) {
            return i3 + i4;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        throw new EOFException();
    }

    private int t(int i) {
        int iMin = Math.min(this.g, i);
        u(iMin);
        return iMin;
    }

    private void u(int i) {
        int i2 = this.g - i;
        this.g = i2;
        this.f = 0;
        byte[] bArr = this.e;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.e = bArr2;
    }

    @Override // e7.r
    public int a(int i) throws IOException {
        k kVar;
        int iT = t(i);
        if (iT == 0) {
            byte[] bArr = this.a;
            kVar = this;
            iT = kVar.s(bArr, 0, Math.min(i, bArr.length), 0, true);
        } else {
            kVar = this;
        }
        kVar.k(iT);
        return iT;
    }

    @Override // e7.r
    public boolean c(int i, boolean z) throws IOException {
        int iT = t(i);
        while (iT < i && iT != -1) {
            iT = s(this.a, -iT, Math.min(i, this.a.length + iT), iT, z);
        }
        k(iT);
        return iT != -1;
    }

    @Override // e7.r
    public boolean d(byte[] bArr, int i, int i2, boolean z) throws IOException {
        int iR = r(bArr, i, i2);
        while (iR < i2 && iR != -1) {
            iR = s(bArr, i, i2, iR, z);
        }
        k(iR);
        return iR != -1;
    }

    @Override // e7.r
    public int e(byte[] bArr, int i, int i2) throws IOException {
        k kVar;
        int iMin;
        q(i2);
        int i3 = this.g;
        int i4 = this.f;
        int i5 = i3 - i4;
        if (i5 == 0) {
            kVar = this;
            iMin = kVar.s(this.e, i4, i2, 0, true);
            if (iMin == -1) {
                return -1;
            }
            kVar.g += iMin;
        } else {
            kVar = this;
            iMin = Math.min(i2, i5);
        }
        System.arraycopy(kVar.e, kVar.f, bArr, i, iMin);
        kVar.f += iMin;
        return iMin;
    }

    @Override // e7.r
    public void f(byte[] bArr, int i, int i2) throws IOException {
        h(bArr, i, i2, false);
    }

    @Override // e7.r
    public long getLength() {
        return this.c;
    }

    @Override // e7.r
    public long getPosition() {
        return this.d;
    }

    @Override // e7.r
    public boolean h(byte[] bArr, int i, int i2, boolean z) throws IOException {
        if (!p(i2, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i2, bArr, i, i2);
        return true;
    }

    @Override // e7.r
    public void i() {
        this.f = 0;
    }

    @Override // e7.r
    public long l() {
        return this.d + ((long) this.f);
    }

    @Override // e7.r
    public void n(int i) throws IOException {
        p(i, false);
    }

    @Override // e7.r
    public void o(int i) throws IOException {
        c(i, false);
    }

    @Override // e7.r
    public boolean p(int i, boolean z) throws IOException {
        q(i);
        int iS = this.g - this.f;
        while (iS < i) {
            k kVar = this;
            int i2 = i;
            boolean z2 = z;
            iS = kVar.s(this.e, this.f, i2, iS, z2);
            if (iS == -1) {
                return false;
            }
            kVar.g = kVar.f + iS;
            this = kVar;
            i = i2;
            z = z2;
        }
        this.f += i;
        return true;
    }

    @Override // e7.r
    public int read(byte[] bArr, int i, int i2) throws IOException {
        k kVar;
        int iR = r(bArr, i, i2);
        if (iR == 0) {
            kVar = this;
            iR = kVar.s(bArr, i, i2, 0, true);
        } else {
            kVar = this;
        }
        kVar.k(iR);
        return iR;
    }

    @Override // e7.r
    public void readFully(byte[] bArr, int i, int i2) throws IOException {
        d(bArr, i, i2, false);
    }
}
