package p042d1;

import J0.InterfaceC0890i;
import J0.v;
import M0.G;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: renamed from: d1.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultExtractorInput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C3274i implements InterfaceC3282q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0890i f32623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f32624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f32625d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f32627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f32628g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f32626e = new byte[65536];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f32622a = new byte[4096];

    static {
        v.a("media3.extractor");
    }

    public C3274i(InterfaceC0890i interfaceC0890i, long j10, long j11) {
        this.f32623b = interfaceC0890i;
        this.f32625d = j10;
        this.f32624c = j11;
    }

    private void p(int i10) {
        if (i10 != -1) {
            this.f32625d += (long) i10;
        }
    }

    private void q(int i10) {
        int i11 = this.f32627f + i10;
        byte[] bArr = this.f32626e;
        if (i11 > bArr.length) {
            this.f32626e = Arrays.copyOf(this.f32626e, G.o(bArr.length * 2, 65536 + i11, i11 + 524288));
        }
    }

    private int r(byte[] bArr, int i10, int i11) {
        int i12 = this.f32628g;
        if (i12 == 0) {
            return 0;
        }
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f32626e, 0, bArr, i10, iMin);
        v(iMin);
        return iMin;
    }

    private int s(byte[] bArr, int i10, int i11, int i12, boolean z10) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int iC = this.f32623b.c(bArr, i10 + i12, i11 - i12);
        if (iC != -1) {
            return i12 + iC;
        }
        if (i12 == 0 && z10) {
            return -1;
        }
        throw new EOFException();
    }

    private int t(int i10) {
        int iMin = Math.min(this.f32628g, i10);
        v(iMin);
        return iMin;
    }

    private void v(int i10) {
        int i11 = this.f32628g - i10;
        this.f32628g = i11;
        this.f32627f = 0;
        byte[] bArr = this.f32626e;
        byte[] bArr2 = i11 < bArr.length - 524288 ? new byte[65536 + i11] : bArr;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        this.f32626e = bArr2;
    }

    @Override // p042d1.InterfaceC3282q
    public int a(int i10) throws IOException {
        C3274i c3274i;
        int iT = t(i10);
        if (iT == 0) {
            byte[] bArr = this.f32622a;
            c3274i = this;
            iT = c3274i.s(bArr, 0, Math.min(i10, bArr.length), 0, true);
        } else {
            c3274i = this;
        }
        c3274i.p(iT);
        return iT;
    }

    @Override // p042d1.InterfaceC3282q
    public long b() {
        return this.f32624c;
    }

    @Override // p042d1.InterfaceC3282q, J0.InterfaceC0890i
    public int c(byte[] bArr, int i10, int i11) throws IOException {
        C3274i c3274i;
        int iR = r(bArr, i10, i11);
        if (iR == 0) {
            c3274i = this;
            iR = c3274i.s(bArr, i10, i11, 0, true);
        } else {
            c3274i = this;
        }
        c3274i.p(iR);
        return iR;
    }

    @Override // p042d1.InterfaceC3282q
    public boolean d(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        if (!n(i11, z10)) {
            return false;
        }
        System.arraycopy(this.f32626e, this.f32627f - i11, bArr, i10, i11);
        return true;
    }

    @Override // p042d1.InterfaceC3282q
    public void f() {
        this.f32627f = 0;
    }

    @Override // p042d1.InterfaceC3282q
    public boolean g(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        int iR = r(bArr, i10, i11);
        while (iR < i11 && iR != -1) {
            iR = s(bArr, i10, i11, iR, z10);
        }
        p(iR);
        return iR != -1;
    }

    @Override // p042d1.InterfaceC3282q
    public long getPosition() {
        return this.f32625d;
    }

    @Override // p042d1.InterfaceC3282q
    public long j() {
        return this.f32625d + ((long) this.f32627f);
    }

    @Override // p042d1.InterfaceC3282q
    public void k(int i10) throws IOException {
        n(i10, false);
    }

    @Override // p042d1.InterfaceC3282q
    public int l(byte[] bArr, int i10, int i11) throws IOException {
        C3274i c3274i;
        int iMin;
        q(i11);
        int i12 = this.f32628g;
        int i13 = this.f32627f;
        int i14 = i12 - i13;
        if (i14 == 0) {
            c3274i = this;
            iMin = c3274i.s(this.f32626e, i13, i11, 0, true);
            if (iMin == -1) {
                return -1;
            }
            c3274i.f32628g += iMin;
        } else {
            c3274i = this;
            iMin = Math.min(i11, i14);
        }
        System.arraycopy(c3274i.f32626e, c3274i.f32627f, bArr, i10, iMin);
        c3274i.f32627f += iMin;
        return iMin;
    }

    @Override // p042d1.InterfaceC3282q
    public void m(int i10) throws IOException {
        u(i10, false);
    }

    @Override // p042d1.InterfaceC3282q
    public boolean n(int i10, boolean z10) throws IOException {
        q(i10);
        int iS = this.f32628g - this.f32627f;
        while (iS < i10) {
            C3274i c3274i = this;
            int i11 = i10;
            boolean z11 = z10;
            iS = c3274i.s(this.f32626e, this.f32627f, i11, iS, z11);
            if (iS == -1) {
                return false;
            }
            c3274i.f32628g = c3274i.f32627f + iS;
            this = c3274i;
            i10 = i11;
            z10 = z11;
        }
        this.f32627f += i10;
        return true;
    }

    @Override // p042d1.InterfaceC3282q
    public void o(byte[] bArr, int i10, int i11) throws IOException {
        d(bArr, i10, i11, false);
    }

    @Override // p042d1.InterfaceC3282q
    public void readFully(byte[] bArr, int i10, int i11) throws IOException {
        g(bArr, i10, i11, false);
    }

    public boolean u(int i10, boolean z10) throws IOException {
        int iT = t(i10);
        while (iT < i10 && iT != -1) {
            iT = s(this.f32622a, -iT, Math.min(i10, this.f32622a.length + iT), iT, z10);
        }
        p(iT);
        return iT != -1;
    }
}
