package x6;

import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.google.common.base.s;
import h6.c0;
import h6.q0;
import ka0.d;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a {
    private static final byte[] l = new byte[0];
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final byte d;
    public final boolean e;
    public final byte f;
    public final int g;
    public final long h;
    public final int i;
    public final byte[] j;
    public final byte[] k;

    public static final class b {
        private boolean a;
        private boolean b;
        private byte c;
        private int d;
        private long e;
        private int f;
        private byte[] g = a.l;
        private byte[] h = a.l;

        public a i() {
            return new a(this);
        }

        public b j(byte[] bArr) {
            s.s(bArr);
            this.g = bArr;
            return this;
        }

        public b k(boolean z) {
            this.b = z;
            return this;
        }

        public b l(boolean z) {
            this.a = z;
            return this;
        }

        public b m(byte[] bArr) {
            s.s(bArr);
            this.h = bArr;
            return this;
        }

        public b n(byte b) {
            this.c = b;
            return this;
        }

        public b o(int i) {
            s.d(i >= 0 && i <= 65535);
            this.d = i & 65535;
            return this;
        }

        public b p(int i) {
            this.f = i;
            return this;
        }

        public b q(long j) {
            this.e = j;
            return this;
        }
    }

    public static int b(int i) {
        return d.g(i + 1, 65536);
    }

    public static int c(int i) {
        return d.g(i - 1, 65536);
    }

    public static a d(c0 c0Var) {
        byte[] bArr;
        if (c0Var.a() < 12) {
            return null;
        }
        int iQ = c0Var.Q();
        byte b2 = (byte) (iQ >> 6);
        boolean z = ((iQ >> 5) & 1) == 1;
        byte b3 = (byte) (iQ & 15);
        boolean z2 = ((iQ >> 4) & 1) == 1;
        if (b2 != 2) {
            return null;
        }
        int iQ2 = c0Var.Q();
        boolean z3 = ((iQ2 >> 7) & 1) == 1;
        byte b4 = (byte) (iQ2 & SignalFilter.MAX_RSSI);
        int iY = c0Var.Y();
        long jS = c0Var.S();
        int iZ = c0Var.z();
        if (b3 > 0) {
            bArr = new byte[b3 * 4];
            for (int i = 0; i < b3; i++) {
                c0Var.u(bArr, i * 4, 4);
            }
        } else {
            bArr = l;
        }
        if (z2) {
            c0Var.g0(2);
            short sM = c0Var.M();
            if (sM != 0) {
                c0Var.g0(sM * 4);
            }
        }
        byte[] bArr2 = new byte[c0Var.a()];
        c0Var.u(bArr2, 0, c0Var.a());
        return new b().l(z).k(z3).n(b4).o(iY).q(jS).p(iZ).j(bArr).m(bArr2).i();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f == aVar.f && this.g == aVar.g && this.e == aVar.e && this.h == aVar.h && this.i == aVar.i) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = (((((527 + this.f) * 31) + this.g) * 31) + (this.e ? 1 : 0)) * 31;
        long j = this.h;
        return ((i + ((int) (j ^ (j >>> 32)))) * 31) + this.i;
    }

    public String toString() {
        return q0.G("RtpPacket(payloadType=%d, seq=%d, timestamp=%d, ssrc=%x, marker=%b)", Byte.valueOf(this.f), Integer.valueOf(this.g), Long.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.e));
    }

    private a(b bVar) {
        this.a = (byte) 2;
        this.b = bVar.a;
        this.c = false;
        this.e = bVar.b;
        this.f = bVar.c;
        this.g = bVar.d;
        this.h = bVar.e;
        this.i = bVar.f;
        byte[] bArr = bVar.g;
        this.j = bArr;
        this.d = (byte) (bArr.length / 4);
        this.k = bVar.h;
    }
}
