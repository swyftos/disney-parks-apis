package p023e1;

import K0.InterfaceC0402i;
import K0.v;
import N0.G;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: renamed from: e1.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultExtractorInput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1154i implements InterfaceC1162q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0402i f17116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f17117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f17118d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17120f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17121g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f17119e = new byte[65536];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f17115a = new byte[4096];

    static {
        v.a("media3.extractor");
    }

    public C1154i(InterfaceC0402i interfaceC0402i, long j5, long j6) {
        this.f17116b = interfaceC0402i;
        this.f17118d = j5;
        this.f17117c = j6;
    }

    private void p(int i5) {
        if (i5 != -1) {
            this.f17118d += (long) i5;
        }
    }

    private void q(int i5) {
        int i6 = this.f17120f + i5;
        byte[] bArr = this.f17119e;
        if (i6 > bArr.length) {
            this.f17119e = Arrays.copyOf(this.f17119e, G.o(bArr.length * 2, 65536 + i6, i6 + 524288));
        }
    }

    private int r(byte[] bArr, int i5, int i6) {
        int i7 = this.f17121g;
        if (i7 == 0) {
            return 0;
        }
        int iMin = Math.min(i7, i6);
        System.arraycopy(this.f17119e, 0, bArr, i5, iMin);
        v(iMin);
        return iMin;
    }

    private int s(byte[] bArr, int i5, int i6, int i7, boolean z4) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int iC = this.f17116b.c(bArr, i5 + i7, i6 - i7);
        if (iC != -1) {
            return i7 + iC;
        }
        if (i7 == 0 && z4) {
            return -1;
        }
        throw new EOFException();
    }

    private int t(int i5) {
        int iMin = Math.min(this.f17121g, i5);
        v(iMin);
        return iMin;
    }

    private void v(int i5) {
        int i6 = this.f17121g - i5;
        this.f17121g = i6;
        this.f17120f = 0;
        byte[] bArr = this.f17119e;
        byte[] bArr2 = i6 < bArr.length - 524288 ? new byte[65536 + i6] : bArr;
        System.arraycopy(bArr, i5, bArr2, 0, i6);
        this.f17119e = bArr2;
    }

    @Override // p023e1.InterfaceC1162q
    public int a(int i5) throws IOException {
        C1154i c1154i;
        int iT = t(i5);
        if (iT == 0) {
            byte[] bArr = this.f17115a;
            c1154i = this;
            iT = c1154i.s(bArr, 0, Math.min(i5, bArr.length), 0, true);
        } else {
            c1154i = this;
        }
        c1154i.p(iT);
        return iT;
    }

    @Override // p023e1.InterfaceC1162q
    public long b() {
        return this.f17117c;
    }

    @Override // p023e1.InterfaceC1162q, K0.InterfaceC0402i
    public int c(byte[] bArr, int i5, int i6) throws IOException {
        C1154i c1154i;
        int iR = r(bArr, i5, i6);
        if (iR == 0) {
            c1154i = this;
            iR = c1154i.s(bArr, i5, i6, 0, true);
        } else {
            c1154i = this;
        }
        c1154i.p(iR);
        return iR;
    }

    @Override // p023e1.InterfaceC1162q
    public boolean e(byte[] bArr, int i5, int i6, boolean z4) throws IOException {
        if (!n(i6, z4)) {
            return false;
        }
        System.arraycopy(this.f17119e, this.f17120f - i6, bArr, i5, i6);
        return true;
    }

    @Override // p023e1.InterfaceC1162q
    public void g() {
        this.f17120f = 0;
    }

    @Override // p023e1.InterfaceC1162q
    public long getPosition() {
        return this.f17118d;
    }

    @Override // p023e1.InterfaceC1162q
    public boolean i(byte[] bArr, int i5, int i6, boolean z4) throws IOException {
        int iR = r(bArr, i5, i6);
        while (iR < i6 && iR != -1) {
            iR = s(bArr, i5, i6, iR, z4);
        }
        p(iR);
        return iR != -1;
    }

    @Override // p023e1.InterfaceC1162q
    public long j() {
        return this.f17118d + ((long) this.f17120f);
    }

    @Override // p023e1.InterfaceC1162q
    public void k(int i5) throws IOException {
        n(i5, false);
    }

    @Override // p023e1.InterfaceC1162q
    public int l(byte[] bArr, int i5, int i6) throws IOException {
        C1154i c1154i;
        int iMin;
        q(i6);
        int i7 = this.f17121g;
        int i8 = this.f17120f;
        int i9 = i7 - i8;
        if (i9 == 0) {
            c1154i = this;
            iMin = c1154i.s(this.f17119e, i8, i6, 0, true);
            if (iMin == -1) {
                return -1;
            }
            c1154i.f17121g += iMin;
        } else {
            c1154i = this;
            iMin = Math.min(i6, i9);
        }
        System.arraycopy(c1154i.f17119e, c1154i.f17120f, bArr, i5, iMin);
        c1154i.f17120f += iMin;
        return iMin;
    }

    @Override // p023e1.InterfaceC1162q
    public void m(int i5) throws IOException {
        u(i5, false);
    }

    @Override // p023e1.InterfaceC1162q
    public boolean n(int i5, boolean z4) throws IOException {
        q(i5);
        int iS = this.f17121g - this.f17120f;
        while (iS < i5) {
            C1154i c1154i = this;
            int i6 = i5;
            boolean z5 = z4;
            iS = c1154i.s(this.f17119e, this.f17120f, i6, iS, z5);
            if (iS == -1) {
                return false;
            }
            c1154i.f17121g = c1154i.f17120f + iS;
            this = c1154i;
            i5 = i6;
            z4 = z5;
        }
        this.f17120f += i5;
        return true;
    }

    @Override // p023e1.InterfaceC1162q
    public void o(byte[] bArr, int i5, int i6) throws IOException {
        e(bArr, i5, i6, false);
    }

    @Override // p023e1.InterfaceC1162q
    public void readFully(byte[] bArr, int i5, int i6) throws IOException {
        i(bArr, i5, i6, false);
    }

    public boolean u(int i5, boolean z4) throws IOException {
        int iT = t(i5);
        while (iT < i5 && iT != -1) {
            iT = s(this.f17115a, -iT, Math.min(i5, this.f17115a.length + iT), iT, z4);
        }
        p(iT);
        return iT != -1;
    }
}
