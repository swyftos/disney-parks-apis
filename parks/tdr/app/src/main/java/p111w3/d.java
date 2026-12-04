package p111w3;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: GifHeaderParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f21097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f21098c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f21096a = new byte[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21099d = 0;

    private boolean b() {
        return this.f21098c.f21084b != 0;
    }

    private int d() {
        try {
            return this.f21097b.get() & 255;
        } catch (Exception unused) {
            this.f21098c.f21084b = 1;
            return 0;
        }
    }

    private void e() {
        this.f21098c.f21086d.f21072a = n();
        this.f21098c.f21086d.f21073b = n();
        this.f21098c.f21086d.f21074c = n();
        this.f21098c.f21086d.f21075d = n();
        int iD = d();
        boolean z4 = (iD & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iD & 7) + 1);
        b bVar = this.f21098c.f21086d;
        bVar.f21076e = (iD & 64) != 0;
        if (z4) {
            bVar.f21082k = g(iPow);
        } else {
            bVar.f21082k = null;
        }
        this.f21098c.f21086d.f21081j = this.f21097b.position();
        r();
        if (b()) {
            return;
        }
        c cVar = this.f21098c;
        cVar.f21085c++;
        cVar.f21087e.add(cVar.f21086d);
    }

    private void f() {
        int iD = d();
        this.f21099d = iD;
        if (iD <= 0) {
            return;
        }
        int i5 = 0;
        int i6 = 0;
        while (true) {
            try {
                int i7 = this.f21099d;
                if (i5 >= i7) {
                    return;
                }
                i6 = i7 - i5;
                this.f21097b.get(this.f21096a, i5, i6);
                i5 += i6;
            } catch (Exception e5) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i5 + " count: " + i6 + " blockSize: " + this.f21099d, e5);
                }
                this.f21098c.f21084b = 1;
                return;
            }
        }
    }

    private int[] g(int i5) {
        byte[] bArr = new byte[i5 * 3];
        int[] iArr = null;
        try {
            this.f21097b.get(bArr);
            iArr = new int[256];
            int i6 = 0;
            int i7 = 0;
            while (i6 < i5) {
                int i8 = bArr[i7] & 255;
                int i9 = i7 + 2;
                int i10 = bArr[i7 + 1] & 255;
                i7 += 3;
                int i11 = i6 + 1;
                iArr[i6] = (i10 << 8) | (i8 << 16) | (-16777216) | (bArr[i9] & 255);
                i6 = i11;
            }
            return iArr;
        } catch (BufferUnderflowException e5) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e5);
            }
            this.f21098c.f21084b = 1;
            return iArr;
        }
    }

    private void h() {
        i(Integer.MAX_VALUE);
    }

    private void i(int i5) {
        boolean z4 = false;
        while (!z4 && !b() && this.f21098c.f21085c <= i5) {
            int iD = d();
            if (iD == 33) {
                int iD2 = d();
                if (iD2 == 1) {
                    q();
                } else if (iD2 == 249) {
                    this.f21098c.f21086d = new b();
                    j();
                } else if (iD2 == 254) {
                    q();
                } else if (iD2 != 255) {
                    q();
                } else {
                    f();
                    StringBuilder sb = new StringBuilder();
                    for (int i6 = 0; i6 < 11; i6++) {
                        sb.append((char) this.f21096a[i6]);
                    }
                    if (sb.toString().equals("NETSCAPE2.0")) {
                        m();
                    } else {
                        q();
                    }
                }
            } else if (iD == 44) {
                c cVar = this.f21098c;
                if (cVar.f21086d == null) {
                    cVar.f21086d = new b();
                }
                e();
            } else if (iD != 59) {
                this.f21098c.f21084b = 1;
            } else {
                z4 = true;
            }
        }
    }

    private void j() {
        d();
        int iD = d();
        b bVar = this.f21098c.f21086d;
        int i5 = (iD & 28) >> 2;
        bVar.f21078g = i5;
        if (i5 == 0) {
            bVar.f21078g = 1;
        }
        bVar.f21077f = (iD & 1) != 0;
        int iN = n();
        if (iN < 2) {
            iN = 10;
        }
        b bVar2 = this.f21098c.f21086d;
        bVar2.f21080i = iN * 10;
        bVar2.f21079h = d();
        d();
    }

    private void k() {
        StringBuilder sb = new StringBuilder();
        for (int i5 = 0; i5 < 6; i5++) {
            sb.append((char) d());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f21098c.f21084b = 1;
            return;
        }
        l();
        if (!this.f21098c.f21090h || b()) {
            return;
        }
        c cVar = this.f21098c;
        cVar.f21083a = g(cVar.f21091i);
        c cVar2 = this.f21098c;
        cVar2.f21094l = cVar2.f21083a[cVar2.f21092j];
    }

    private void l() {
        this.f21098c.f21088f = n();
        this.f21098c.f21089g = n();
        int iD = d();
        c cVar = this.f21098c;
        cVar.f21090h = (iD & 128) != 0;
        cVar.f21091i = (int) Math.pow(2.0d, (iD & 7) + 1);
        this.f21098c.f21092j = d();
        this.f21098c.f21093k = d();
    }

    private void m() {
        do {
            f();
            byte[] bArr = this.f21096a;
            if (bArr[0] == 1) {
                this.f21098c.f21095m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f21099d <= 0) {
                return;
            }
        } while (!b());
    }

    private int n() {
        return this.f21097b.getShort();
    }

    private void o() {
        this.f21097b = null;
        Arrays.fill(this.f21096a, (byte) 0);
        this.f21098c = new c();
        this.f21099d = 0;
    }

    private void q() {
        int iD;
        do {
            iD = d();
            this.f21097b.position(Math.min(this.f21097b.position() + iD, this.f21097b.limit()));
        } while (iD > 0);
    }

    private void r() {
        d();
        q();
    }

    public void a() {
        this.f21097b = null;
        this.f21098c = null;
    }

    public c c() {
        if (this.f21097b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (b()) {
            return this.f21098c;
        }
        k();
        if (!b()) {
            h();
            c cVar = this.f21098c;
            if (cVar.f21085c < 0) {
                cVar.f21084b = 1;
            }
        }
        return this.f21098c;
    }

    public d p(ByteBuffer byteBuffer) {
        o();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f21097b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f21097b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
