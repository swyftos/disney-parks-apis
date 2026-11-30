package f6;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.google.common.base.s;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
final class o {
    private final int a;
    private final int b;
    private final float c;
    private final float d;
    private final float e;
    private final int f;
    private final int g;
    private final int h;
    private final b<?> i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private double q;

    private final class a implements b<float[]> {
        private final float[] a;
        private float[] b;
        private float[] c;
        private float[] d;
        private double e;
        private double f;
        private double g;

        a() {
            this.a = new float[o.this.h];
            this.b = new float[o.this.h * o.this.b];
            this.c = new float[o.this.h * o.this.b];
            this.d = new float[o.this.h * o.this.b];
        }

        private float[] r(float[] fArr, int i, int i2) {
            int length = fArr.length / o.this.b;
            return i + i2 <= length ? fArr : Arrays.copyOf(fArr, (((length * 3) / 2) + i2) * o.this.b);
        }

        private int s(float[] fArr, int i, int i2, int i3) {
            int i4 = o.this.b * i;
            double d = 1.0d;
            int i5 = 0;
            double d2 = 0.0d;
            int i10 = 255;
            int i11 = i2;
            while (i11 <= i3) {
                double dAbs = 0.0d;
                for (int i12 = 0; i12 < i11; i12++) {
                    dAbs += (double) Math.abs(fArr[i4 + i12] - fArr[(i4 + i11) + i12]);
                }
                int i13 = i4;
                double d3 = i11;
                if (((double) i5) * dAbs < d * d3) {
                    i5 = i11;
                    d = dAbs;
                }
                if (((double) i10) * dAbs > d3 * d2) {
                    i10 = i11;
                    d2 = dAbs;
                }
                i11++;
                i4 = i13;
            }
            this.e = d / ((double) i5);
            this.f = d2 / ((double) i10);
            return i5;
        }

        private float w(float[] fArr, int i, long j, long j2) {
            float f = fArr[i];
            float f2 = fArr[i + o.this.b];
            long j3 = ((long) o.this.n) * j;
            long j4 = ((long) o.this.m) * j2;
            long j5 = ((long) (o.this.m + 1)) * j2;
            long j10 = j5 - j3;
            long j11 = j5 - j4;
            return ((j10 * f) + ((j11 - j10) * f2)) / j11;
        }

        private void x(int i, int i2, float[] fArr, int i3, float[] fArr2, int i4, float[] fArr3, int i5) {
            for (int i10 = 0; i10 < i2; i10++) {
                int i11 = (i3 * i2) + i10;
                int i12 = (i5 * i2) + i10;
                int i13 = (i4 * i2) + i10;
                for (int i14 = 0; i14 < i; i14++) {
                    fArr[i11] = ((fArr2[i13] * (i - i14)) + (fArr3[i12] * i14)) / i;
                    i11 += i2;
                    i13 += i2;
                    i12 += i2;
                }
            }
        }

        @Override // f6.o.b
        public void a(int i, int i2) {
            for (int i3 = 0; i3 < o.this.b * i2; i3++) {
                this.b[i + i3] = 0.0f;
            }
        }

        @Override // f6.o.b
        public void b(int i) {
            this.c = r(this.c, o.this.k, i);
        }

        @Override // f6.o.b
        public boolean c() {
            if (this.e == 0.0d || o.this.p == 0) {
                return false;
            }
            double d = this.f;
            double d2 = this.e;
            return d <= d2 * 3.0d && d2 * 2.0d > this.g * 3.0d;
        }

        @Override // f6.o.b
        public void d(int i) {
            this.b = r(this.b, o.this.j, i);
        }

        @Override // f6.o.b
        public int f() {
            return 4;
        }

        @Override // f6.o.b
        public void flush() {
            this.g = 0.0d;
            this.e = 0.0d;
            this.f = 0.0d;
        }

        @Override // f6.o.b
        public void g(ByteBuffer byteBuffer, int i) {
            byteBuffer.asFloatBuffer().put(this.c, 0, o.this.b * i);
            byteBuffer.position(byteBuffer.position() + (i * f() * o.this.b));
        }

        @Override // f6.o.b
        public void h(int i, int i2) {
            int i3 = o.this.h / i2;
            int i4 = o.this.b * i2;
            int i5 = i * o.this.b;
            for (int i10 = 0; i10 < i3; i10++) {
                double d = 0.0d;
                for (int i11 = 0; i11 < i4; i11++) {
                    d += (double) this.b[(i10 * i4) + i5 + i11];
                }
                this.a[i10] = (float) (d / ((double) i4));
            }
        }

        @Override // f6.o.b
        public int i(int i, int i2, int i3) {
            return s(this.b, i, i2, i3);
        }

        @Override // f6.o.b
        public void j(int i, int i2, int i3, int i4, int i5) {
            float[] fArr = this.c;
            float[] fArr2 = this.b;
            x(i, i2, fArr, i3, fArr2, i4, fArr2, i5);
        }

        @Override // f6.o.b
        public int k(int i, int i2, int i3) {
            return s(this.a, i, i2, i3);
        }

        @Override // f6.o.b
        public void l(int i, long j, long j2) {
            int i2 = 0;
            while (i2 < o.this.b) {
                a aVar = this;
                this.c[(o.this.k * o.this.b) + i2] = aVar.w(this.d, (o.this.b * i) + i2, j, j2);
                i2++;
                this = aVar;
            }
        }

        @Override // f6.o.b
        public void m() {
            this.g = this.e;
        }

        @Override // f6.o.b
        public void p(ByteBuffer byteBuffer, int i) {
            byteBuffer.asFloatBuffer().get(this.b, o.this.j * o.this.b, i / f());
            byteBuffer.position(byteBuffer.position() + i);
        }

        @Override // f6.o.b
        public void q(int i) {
            this.d = r(this.d, o.this.l, i);
        }

        @Override // f6.o.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public float[] e() {
            return this.b;
        }

        @Override // f6.o.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public float[] n() {
            return this.c;
        }

        @Override // f6.o.b
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public float[] o() {
            return this.d;
        }
    }

    private interface b<T> {
        void a(int i, int i2);

        void b(int i);

        boolean c();

        void d(int i);

        T e();

        int f();

        void flush();

        void g(ByteBuffer byteBuffer, int i);

        void h(int i, int i2);

        int i(int i, int i2, int i3);

        void j(int i, int i2, int i3, int i4, int i5);

        int k(int i, int i2, int i3);

        void l(int i, long j, long j2);

        void m();

        T n();

        T o();

        void p(ByteBuffer byteBuffer, int i);

        void q(int i);
    }

    private final class c implements b<short[]> {
        private final short[] a;
        private short[] b;
        private short[] c;
        private short[] d;
        private int e;
        private int f;
        private int g;

        c() {
            this.a = new short[o.this.h];
            this.b = new short[o.this.h * o.this.b];
            this.c = new short[o.this.h * o.this.b];
            this.d = new short[o.this.h * o.this.b];
        }

        private short[] r(short[] sArr, int i, int i2) {
            int length = sArr.length / o.this.b;
            return i + i2 <= length ? sArr : Arrays.copyOf(sArr, (((length * 3) / 2) + i2) * o.this.b);
        }

        private int s(short[] sArr, int i, int i2, int i3) {
            int i4 = i * o.this.b;
            int i5 = ApduCommand.APDU_DATA_MAX_LENGTH;
            int i10 = 1;
            int i11 = 0;
            int i12 = 0;
            while (i2 <= i3) {
                int iAbs = 0;
                for (int i13 = 0; i13 < i2; i13++) {
                    iAbs += Math.abs(sArr[i4 + i13] - sArr[(i4 + i2) + i13]);
                }
                if (iAbs * i11 < i10 * i2) {
                    i11 = i2;
                    i10 = iAbs;
                }
                if (iAbs * i5 > i12 * i2) {
                    i5 = i2;
                    i12 = iAbs;
                }
                i2++;
            }
            this.e = i10 / i11;
            this.f = i12 / i5;
            return i11;
        }

        private short w(short[] sArr, int i, long j, long j2) {
            short s = sArr[i];
            short s2 = sArr[i + o.this.b];
            long j3 = ((long) o.this.n) * j;
            long j4 = ((long) o.this.m) * j2;
            long j5 = ((long) (o.this.m + 1)) * j2;
            long j10 = j5 - j3;
            long j11 = j5 - j4;
            return (short) (((((long) s) * j10) + ((j11 - j10) * ((long) s2))) / j11);
        }

        private void x(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
            for (int i10 = 0; i10 < i2; i10++) {
                int i11 = (i3 * i2) + i10;
                int i12 = (i5 * i2) + i10;
                int i13 = (i4 * i2) + i10;
                for (int i14 = 0; i14 < i; i14++) {
                    sArr[i11] = (short) (((sArr2[i13] * (i - i14)) + (sArr3[i12] * i14)) / i);
                    i11 += i2;
                    i13 += i2;
                    i12 += i2;
                }
            }
        }

        @Override // f6.o.b
        public void a(int i, int i2) {
            for (int i3 = 0; i3 < o.this.b * i2; i3++) {
                this.b[i + i3] = 0;
            }
        }

        @Override // f6.o.b
        public void b(int i) {
            this.c = r(this.c, o.this.k, i);
        }

        @Override // f6.o.b
        public boolean c() {
            if (this.e == 0 || o.this.p == 0) {
                return false;
            }
            int i = this.f;
            int i2 = this.e;
            return i <= i2 * 3 && i2 * 2 > this.g * 3;
        }

        @Override // f6.o.b
        public void d(int i) {
            this.b = r(this.b, o.this.j, i);
        }

        @Override // f6.o.b
        public int f() {
            return 2;
        }

        @Override // f6.o.b
        public void flush() {
            this.g = 0;
            this.e = 0;
            this.f = 0;
        }

        @Override // f6.o.b
        public void g(ByteBuffer byteBuffer, int i) {
            byteBuffer.asShortBuffer().put(this.c, 0, o.this.b * i);
            byteBuffer.position(byteBuffer.position() + (i * f() * o.this.b));
        }

        @Override // f6.o.b
        public void h(int i, int i2) {
            short[] sArr = this.b;
            int i3 = o.this.h / i2;
            int i4 = o.this.b * i2;
            int i5 = i * o.this.b;
            for (int i10 = 0; i10 < i3; i10++) {
                int i11 = 0;
                for (int i12 = 0; i12 < i4; i12++) {
                    i11 += sArr[(i10 * i4) + i5 + i12];
                }
                this.a[i10] = (short) (i11 / i4);
            }
        }

        @Override // f6.o.b
        public int i(int i, int i2, int i3) {
            return s(this.b, i, i2, i3);
        }

        @Override // f6.o.b
        public void j(int i, int i2, int i3, int i4, int i5) {
            short[] sArr = this.c;
            short[] sArr2 = this.b;
            x(i, i2, sArr, i3, sArr2, i4, sArr2, i5);
        }

        @Override // f6.o.b
        public int k(int i, int i2, int i3) {
            return s(this.a, i, i2, i3);
        }

        @Override // f6.o.b
        public void l(int i, long j, long j2) {
            int i2 = 0;
            while (i2 < o.this.b) {
                c cVar = this;
                this.c[(o.this.k * o.this.b) + i2] = cVar.w(this.d, (o.this.b * i) + i2, j, j2);
                i2++;
                this = cVar;
            }
        }

        @Override // f6.o.b
        public void m() {
            this.g = this.e;
        }

        @Override // f6.o.b
        public void p(ByteBuffer byteBuffer, int i) {
            byteBuffer.asShortBuffer().get(this.b, o.this.j * o.this.b, i / 2);
            byteBuffer.position(byteBuffer.position() + i);
        }

        @Override // f6.o.b
        public void q(int i) {
            this.d = r(this.d, o.this.l, i);
        }

        @Override // f6.o.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public short[] e() {
            return this.b;
        }

        @Override // f6.o.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public short[] n() {
            return this.c;
        }

        @Override // f6.o.b
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public short[] o() {
            return this.d;
        }
    }

    public o(int i, int i2, float f, float f2, int i3, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = f;
        this.d = f2;
        this.e = i / i3;
        this.f = i / 400;
        int i4 = i / 65;
        this.g = i4;
        this.h = i4 * 2;
        this.i = z ? new a() : new c();
    }

    private void i(float f, int i) {
        int i2;
        int i3;
        if (this.k == i) {
            return;
        }
        int i4 = this.a;
        long j = (long) (i4 / f);
        long j2 = i4;
        while (j != 0 && j2 != 0 && j % 2 == 0 && j2 % 2 == 0) {
            j /= 2;
            j2 /= 2;
        }
        s(i);
        int i5 = 0;
        while (true) {
            int i10 = this.l;
            if (i5 >= i10 - 1) {
                w(i10 - 1);
                return;
            }
            while (true) {
                i2 = this.m;
                long j3 = ((long) (i2 + 1)) * j;
                i3 = this.n;
                if (j3 <= ((long) i3) * j2) {
                    break;
                }
                this.i.b(1);
                this.i.l(i5, j2, j);
                this.n++;
                this.k++;
            }
            int i11 = i2 + 1;
            this.m = i11;
            if (i11 == j2) {
                this.m = 0;
                s.y(((long) i3) == j);
                this.n = 0;
            }
            i5++;
        }
    }

    private void j(double d) {
        int iY;
        int i = this.j;
        if (i < this.h) {
            return;
        }
        int i2 = 0;
        do {
            if (this.o > 0) {
                iY = k(i2);
            } else {
                int iM = m(i2);
                iY = d > 1.0d ? iM + y(i2, d, iM) : r(i2, d, iM);
            }
            i2 += iY;
        } while (this.h + i2 <= i);
        x(i2);
    }

    private int k(int i) {
        int iMin = Math.min(this.h, this.o);
        l(i, iMin);
        this.o -= iMin;
        return iMin;
    }

    private void l(int i, int i2) {
        this.i.b(i2);
        Object objE = this.i.e();
        int i3 = i * this.b;
        Object objN = this.i.n();
        int i4 = this.k;
        int i5 = this.b;
        System.arraycopy(objE, i3, objN, i4 * i5, i5 * i2);
        this.k += i2;
    }

    private int m(int i) {
        int iK;
        int i2 = this.a;
        int i3 = i2 > 4000 ? i2 / 4000 : 1;
        if (this.b == 1 && i3 == 1) {
            iK = this.i.i(i, this.f, this.g);
        } else {
            this.i.h(i, i3);
            int iK2 = this.i.k(0, this.f / i3, this.g / i3);
            if (i3 != 1) {
                int i4 = iK2 * i3;
                int i5 = i3 * 4;
                int i10 = i4 - i5;
                int i11 = i4 + i5;
                int i12 = this.f;
                if (i10 < i12) {
                    i10 = i12;
                }
                int i13 = this.g;
                if (i11 > i13) {
                    i11 = i13;
                }
                if (this.b == 1) {
                    iK = this.i.i(i, i10, i11);
                } else {
                    this.i.h(i, 1);
                    iK = this.i.k(0, i10, i11);
                }
            } else {
                iK = iK2;
            }
        }
        int i14 = this.i.c() ? this.p : iK;
        this.i.m();
        this.p = iK;
        return i14;
    }

    private int r(int i, double d, int i2) {
        int i3;
        if (d < 0.5d) {
            double d2 = ((((double) i2) * d) / (1.0d - d)) + this.q;
            int iRound = (int) Math.round(d2);
            this.q = d2 - ((double) iRound);
            i3 = iRound;
        } else {
            double d3 = ((((double) i2) * ((2.0d * d) - 1.0d)) / (1.0d - d)) + this.q;
            int iRound2 = (int) Math.round(d3);
            this.o = iRound2;
            this.q = d3 - ((double) iRound2);
            i3 = i2;
        }
        int i4 = i2 + i3;
        this.i.b(i4);
        Object objE = this.i.e();
        int i5 = this.b * i;
        Object objN = this.i.n();
        int i10 = this.k;
        int i11 = this.b;
        System.arraycopy(objE, i5, objN, i10 * i11, i11 * i2);
        this.i.j(i3, this.b, this.k + i2, i + i2, i);
        this.k += i4;
        return i3;
    }

    private void s(int i) {
        int i2 = this.k - i;
        this.i.q(i2);
        Object objN = this.i.n();
        int i3 = this.b * i;
        Object objO = this.i.o();
        int i4 = this.l;
        int i5 = this.b;
        System.arraycopy(objN, i3, objO, i4 * i5, i5 * i2);
        this.k = i;
        this.l += i2;
    }

    private void t() {
        int i = this.k;
        float f = this.c;
        float f2 = this.d;
        double d = f / f2;
        float f3 = this.e * f2;
        if (d > 1.0000100135803223d || d < 0.9999899864196777d) {
            j(d);
        } else {
            l(0, this.j);
            this.j = 0;
        }
        if (f3 != 1.0f) {
            i(f3, i);
        }
    }

    private void w(int i) {
        if (i == 0) {
            return;
        }
        System.arraycopy(this.i.o(), this.b * i, this.i.o(), 0, (this.l - i) * this.b);
        this.l -= i;
    }

    private void x(int i) {
        int i2 = this.j - i;
        System.arraycopy(this.i.e(), i * this.b, this.i.e(), 0, this.b * i2);
        this.j = i2;
    }

    private int y(int i, double d, int i2) {
        int i3;
        if (d >= 2.0d) {
            double d2 = (((double) i2) / (d - 1.0d)) + this.q;
            int iRound = (int) Math.round(d2);
            this.q = d2 - ((double) iRound);
            i3 = iRound;
        } else {
            double d3 = ((((double) i2) * (2.0d - d)) / (d - 1.0d)) + this.q;
            int iRound2 = (int) Math.round(d3);
            this.o = iRound2;
            this.q = d3 - ((double) iRound2);
            i3 = i2;
        }
        this.i.b(i3);
        this.i.j(i3, this.b, this.k, i, i + i2);
        this.k += i3;
        return i3;
    }

    public void n() {
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0.0d;
        this.i.flush();
    }

    public void o(ByteBuffer byteBuffer) {
        s.y(this.k >= 0);
        int iMin = Math.min(byteBuffer.remaining() / (this.b * this.i.f()), this.k);
        this.i.g(byteBuffer, iMin);
        this.k -= iMin;
        System.arraycopy(this.i.n(), iMin * this.b, this.i.n(), 0, this.k * this.b);
    }

    public int p() {
        s.y(this.k >= 0);
        return this.k * this.b * this.i.f();
    }

    public int q() {
        return this.j * this.b * this.i.f();
    }

    public void u() {
        int i = this.j;
        float f = this.c;
        float f2 = this.d;
        double d = f / f2;
        double d2 = this.e * f2;
        int i2 = this.o;
        int i3 = this.k + ((int) ((((((((double) (i - i2)) / d) + ((double) i2)) + this.q) + ((double) this.l)) / d2) + 0.5d));
        this.q = 0.0d;
        this.i.d((this.h * 2) + i);
        this.i.a(i * this.b, this.h * 2);
        this.j += this.h * 2;
        t();
        if (this.k > i3) {
            this.k = Math.max(i3, 0);
        }
        this.j = 0;
        this.o = 0;
        this.l = 0;
    }

    public void v(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        int iF = iRemaining / (this.b * this.i.f());
        this.i.d(iF);
        this.i.p(byteBuffer, iRemaining);
        this.j += iF;
        t();
    }
}
