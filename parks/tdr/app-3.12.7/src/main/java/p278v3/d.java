package p278v3;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: GifHeaderParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f57327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f57328c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f57326a = new byte[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f57329d = 0;

    private boolean b() {
        return this.f57328c.f57314b != 0;
    }

    private int d() {
        try {
            return this.f57327b.get() & 255;
        } catch (Exception unused) {
            this.f57328c.f57314b = 1;
            return 0;
        }
    }

    private void e() {
        this.f57328c.f57316d.f57302a = n();
        this.f57328c.f57316d.f57303b = n();
        this.f57328c.f57316d.f57304c = n();
        this.f57328c.f57316d.f57305d = n();
        int iD = d();
        boolean z10 = (iD & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iD & 7) + 1);
        b bVar = this.f57328c.f57316d;
        bVar.f57306e = (iD & 64) != 0;
        if (z10) {
            bVar.f57312k = g(iPow);
        } else {
            bVar.f57312k = null;
        }
        this.f57328c.f57316d.f57311j = this.f57327b.position();
        r();
        if (b()) {
            return;
        }
        c cVar = this.f57328c;
        cVar.f57315c++;
        cVar.f57317e.add(cVar.f57316d);
    }

    private void f() {
        int iD = d();
        this.f57329d = iD;
        if (iD <= 0) {
            return;
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            try {
                int i12 = this.f57329d;
                if (i10 >= i12) {
                    return;
                }
                i11 = i12 - i10;
                this.f57327b.get(this.f57326a, i10, i11);
                i10 += i11;
            } catch (Exception e10) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i10 + " count: " + i11 + " blockSize: " + this.f57329d, e10);
                }
                this.f57328c.f57314b = 1;
                return;
            }
        }
    }

    private int[] g(int i10) {
        byte[] bArr = new byte[i10 * 3];
        int[] iArr = null;
        try {
            this.f57327b.get(bArr);
            iArr = new int[256];
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                int i13 = bArr[i12] & 255;
                int i14 = i12 + 2;
                int i15 = bArr[i12 + 1] & 255;
                i12 += 3;
                int i16 = i11 + 1;
                iArr[i11] = (i15 << 8) | (i13 << 16) | (-16777216) | (bArr[i14] & 255);
                i11 = i16;
            }
            return iArr;
        } catch (BufferUnderflowException e10) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e10);
            }
            this.f57328c.f57314b = 1;
            return iArr;
        }
    }

    private void h() {
        i(Integer.MAX_VALUE);
    }

    private void i(int i10) {
        boolean z10 = false;
        while (!z10 && !b() && this.f57328c.f57315c <= i10) {
            int iD = d();
            if (iD == 33) {
                int iD2 = d();
                if (iD2 == 1) {
                    q();
                } else if (iD2 == 249) {
                    this.f57328c.f57316d = new b();
                    j();
                } else if (iD2 == 254) {
                    q();
                } else if (iD2 != 255) {
                    q();
                } else {
                    f();
                    StringBuilder sb2 = new StringBuilder();
                    for (int i11 = 0; i11 < 11; i11++) {
                        sb2.append((char) this.f57326a[i11]);
                    }
                    if (sb2.toString().equals("NETSCAPE2.0")) {
                        m();
                    } else {
                        q();
                    }
                }
            } else if (iD == 44) {
                c cVar = this.f57328c;
                if (cVar.f57316d == null) {
                    cVar.f57316d = new b();
                }
                e();
            } else if (iD != 59) {
                this.f57328c.f57314b = 1;
            } else {
                z10 = true;
            }
        }
    }

    private void j() {
        d();
        int iD = d();
        b bVar = this.f57328c.f57316d;
        int i10 = (iD & 28) >> 2;
        bVar.f57308g = i10;
        if (i10 == 0) {
            bVar.f57308g = 1;
        }
        bVar.f57307f = (iD & 1) != 0;
        int iN = n();
        if (iN < 2) {
            iN = 10;
        }
        b bVar2 = this.f57328c.f57316d;
        bVar2.f57310i = iN * 10;
        bVar2.f57309h = d();
        d();
    }

    private void k() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 6; i10++) {
            sb2.append((char) d());
        }
        if (!sb2.toString().startsWith("GIF")) {
            this.f57328c.f57314b = 1;
            return;
        }
        l();
        if (!this.f57328c.f57320h || b()) {
            return;
        }
        c cVar = this.f57328c;
        cVar.f57313a = g(cVar.f57321i);
        c cVar2 = this.f57328c;
        cVar2.f57324l = cVar2.f57313a[cVar2.f57322j];
    }

    private void l() {
        this.f57328c.f57318f = n();
        this.f57328c.f57319g = n();
        int iD = d();
        c cVar = this.f57328c;
        cVar.f57320h = (iD & 128) != 0;
        cVar.f57321i = (int) Math.pow(2.0d, (iD & 7) + 1);
        this.f57328c.f57322j = d();
        this.f57328c.f57323k = d();
    }

    private void m() {
        do {
            f();
            byte[] bArr = this.f57326a;
            if (bArr[0] == 1) {
                this.f57328c.f57325m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f57329d <= 0) {
                return;
            }
        } while (!b());
    }

    private int n() {
        return this.f57327b.getShort();
    }

    private void o() {
        this.f57327b = null;
        Arrays.fill(this.f57326a, (byte) 0);
        this.f57328c = new c();
        this.f57329d = 0;
    }

    private void q() {
        int iD;
        do {
            iD = d();
            this.f57327b.position(Math.min(this.f57327b.position() + iD, this.f57327b.limit()));
        } while (iD > 0);
    }

    private void r() {
        d();
        q();
    }

    public void a() {
        this.f57327b = null;
        this.f57328c = null;
    }

    public c c() {
        if (this.f57327b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (b()) {
            return this.f57328c;
        }
        k();
        if (!b()) {
            h();
            c cVar = this.f57328c;
            if (cVar.f57315c < 0) {
                cVar.f57314b = 1;
            }
        }
        return this.f57328c;
    }

    public d p(ByteBuffer byteBuffer) {
        o();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f57327b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f57327b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
