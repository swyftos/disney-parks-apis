package j7;

import androidx.recyclerview.widget.RecyclerView;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class k implements r {
    private final e6.h b;
    private final long c;
    private long d;
    private int f;
    private int g;
    private byte[] e = new byte[65536];
    private final byte[] a = new byte[RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT];

    static {
        e6.s.a("media3.extractor");
    }

    public k(e6.h hVar, long j, long j2) {
        this.b = hVar;
        this.d = j;
        this.c = j2;
    }

    private void d(int i) {
        if (i != -1) {
            this.d += (long) i;
        }
    }

    private void f(int i) {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (i2 > bArr.length) {
            this.e = Arrays.copyOf(this.e, h6.q0.o(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    private int g(byte[] bArr, int i, int i2) {
        int i3 = this.g;
        if (i3 == 0) {
            return 0;
        }
        int iMin = Math.min(i3, i2);
        System.arraycopy(this.e, 0, bArr, i, iMin);
        j(iMin);
        return iMin;
    }

    private int h(byte[] bArr, int i, int i2, int i3, boolean z) throws IOException {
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

    private int i(int i) {
        int iMin = Math.min(this.g, i);
        j(iMin);
        return iMin;
    }

    private void j(int i) {
        int i2 = this.g - i;
        this.g = i2;
        this.f = 0;
        byte[] bArr = this.e;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.e = bArr2;
    }

    @Override // j7.r
    public boolean advancePeekPosition(int i, boolean z) throws IOException {
        f(i);
        int iH = this.g - this.f;
        while (iH < i) {
            k kVar = this;
            int i2 = i;
            boolean z2 = z;
            iH = kVar.h(this.e, this.f, i2, iH, z2);
            if (iH == -1) {
                return false;
            }
            kVar.g = kVar.f + iH;
            this = kVar;
            i = i2;
            z = z2;
        }
        this.f += i;
        return true;
    }

    @Override // j7.r
    public long getLength() {
        return this.c;
    }

    @Override // j7.r
    public long getPeekPosition() {
        return this.d + ((long) this.f);
    }

    @Override // j7.r
    public long getPosition() {
        return this.d;
    }

    @Override // j7.r
    public int peek(byte[] bArr, int i, int i2) throws IOException {
        k kVar;
        int iMin;
        f(i2);
        int i3 = this.g;
        int i4 = this.f;
        int i5 = i3 - i4;
        if (i5 == 0) {
            kVar = this;
            iMin = kVar.h(this.e, i4, i2, 0, true);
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

    @Override // j7.r
    public boolean peekFully(byte[] bArr, int i, int i2, boolean z) throws IOException {
        if (!advancePeekPosition(i2, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i2, bArr, i, i2);
        return true;
    }

    @Override // j7.r, e6.h
    public int read(byte[] bArr, int i, int i2) throws IOException {
        k kVar;
        int iG = g(bArr, i, i2);
        if (iG == 0) {
            kVar = this;
            iG = kVar.h(bArr, i, i2, 0, true);
        } else {
            kVar = this;
        }
        kVar.d(iG);
        return iG;
    }

    @Override // j7.r
    public boolean readFully(byte[] bArr, int i, int i2, boolean z) throws IOException {
        int iG = g(bArr, i, i2);
        while (iG < i2 && iG != -1) {
            iG = h(bArr, i, i2, iG, z);
        }
        d(iG);
        return iG != -1;
    }

    @Override // j7.r
    public void resetPeekPosition() {
        this.f = 0;
    }

    @Override // j7.r
    public int skip(int i) throws IOException {
        k kVar;
        int i2 = i(i);
        if (i2 == 0) {
            byte[] bArr = this.a;
            kVar = this;
            i2 = kVar.h(bArr, 0, Math.min(i, bArr.length), 0, true);
        } else {
            kVar = this;
        }
        kVar.d(i2);
        return i2;
    }

    @Override // j7.r
    public boolean skipFully(int i, boolean z) throws IOException {
        int i2 = i(i);
        while (i2 < i && i2 != -1) {
            i2 = h(this.a, -i2, Math.min(i, this.a.length + i2), i2, z);
        }
        d(i2);
        return i2 != -1;
    }

    @Override // j7.r
    public void peekFully(byte[] bArr, int i, int i2) throws IOException {
        peekFully(bArr, i, i2, false);
    }

    @Override // j7.r
    public void readFully(byte[] bArr, int i, int i2) throws IOException {
        readFully(bArr, i, i2, false);
    }

    @Override // j7.r
    public void skipFully(int i) throws IOException {
        skipFully(i, false);
    }

    @Override // j7.r
    public void advancePeekPosition(int i) throws IOException {
        advancePeekPosition(i, false);
    }
}
