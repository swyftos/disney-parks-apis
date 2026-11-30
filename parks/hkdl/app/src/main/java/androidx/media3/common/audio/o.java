package androidx.media3.common.audio;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f8817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f8818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f8819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f8820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f8821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f8822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f8823h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b<?> f8824i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f8825j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f8826k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f8827l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f8828m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f8829n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f8830o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f8831p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private double f8832q;

    private final class a implements b<float[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float[] f8833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float[] f8834b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float[] f8835c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float[] f8836d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private double f8837e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private double f8838f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private double f8839g;

        a() {
            this.f8833a = new float[o.this.f8823h];
            this.f8834b = new float[o.this.f8823h * o.this.f8817b];
            this.f8835c = new float[o.this.f8823h * o.this.f8817b];
            this.f8836d = new float[o.this.f8823h * o.this.f8817b];
        }

        private float[] r(float[] fArr, int i6, int i7) {
            int length = fArr.length / o.this.f8817b;
            return i6 + i7 <= length ? fArr : Arrays.copyOf(fArr, (((length * 3) / 2) + i7) * o.this.f8817b);
        }

        private int s(float[] fArr, int i6, int i7, int i8) {
            int i9 = o.this.f8817b * i6;
            double d7 = 1.0d;
            int i10 = 0;
            double d8 = 0.0d;
            int i11 = 255;
            int i12 = i7;
            while (i12 <= i8) {
                double dAbs = 0.0d;
                for (int i13 = 0; i13 < i12; i13++) {
                    dAbs += (double) Math.abs(fArr[i9 + i13] - fArr[(i9 + i12) + i13]);
                }
                int i14 = i9;
                double d9 = i12;
                if (((double) i10) * dAbs < d7 * d9) {
                    i10 = i12;
                    d7 = dAbs;
                }
                if (((double) i11) * dAbs > d9 * d8) {
                    i11 = i12;
                    d8 = dAbs;
                }
                i12++;
                i9 = i14;
            }
            this.f8837e = d7 / ((double) i10);
            this.f8838f = d8 / ((double) i11);
            return i10;
        }

        private float w(float[] fArr, int i6, long j6, long j7) {
            float f6 = fArr[i6];
            float f7 = fArr[i6 + o.this.f8817b];
            long j8 = ((long) o.this.f8829n) * j6;
            long j9 = ((long) o.this.f8828m) * j7;
            long j10 = ((long) (o.this.f8828m + 1)) * j7;
            long j11 = j10 - j8;
            long j12 = j10 - j9;
            return ((j11 * f6) + ((j12 - j11) * f7)) / j12;
        }

        private void x(int i6, int i7, float[] fArr, int i8, float[] fArr2, int i9, float[] fArr3, int i10) {
            for (int i11 = 0; i11 < i7; i11++) {
                int i12 = (i8 * i7) + i11;
                int i13 = (i10 * i7) + i11;
                int i14 = (i9 * i7) + i11;
                for (int i15 = 0; i15 < i6; i15++) {
                    fArr[i12] = ((fArr2[i14] * (i6 - i15)) + (fArr3[i13] * i15)) / i6;
                    i12 += i7;
                    i14 += i7;
                    i13 += i7;
                }
            }
        }

        @Override // androidx.media3.common.audio.o.b
        public void a(int i6, int i7) {
            for (int i8 = 0; i8 < o.this.f8817b * i7; i8++) {
                this.f8834b[i6 + i8] = 0.0f;
            }
        }

        @Override // androidx.media3.common.audio.o.b
        public void b(int i6) {
            this.f8835c = r(this.f8835c, o.this.f8826k, i6);
        }

        @Override // androidx.media3.common.audio.o.b
        public boolean c() {
            if (this.f8837e == 0.0d || o.this.f8831p == 0) {
                return false;
            }
            double d7 = this.f8838f;
            double d8 = this.f8837e;
            return d7 <= d8 * 3.0d && d8 * 2.0d > this.f8839g * 3.0d;
        }

        @Override // androidx.media3.common.audio.o.b
        public void d(int i6) {
            this.f8834b = r(this.f8834b, o.this.f8825j, i6);
        }

        @Override // androidx.media3.common.audio.o.b
        public int f() {
            return 4;
        }

        @Override // androidx.media3.common.audio.o.b
        public void flush() {
            this.f8839g = 0.0d;
            this.f8837e = 0.0d;
            this.f8838f = 0.0d;
        }

        @Override // androidx.media3.common.audio.o.b
        public void g(ByteBuffer byteBuffer, int i6) {
            byteBuffer.asFloatBuffer().put(this.f8835c, 0, o.this.f8817b * i6);
            byteBuffer.position(byteBuffer.position() + (i6 * f() * o.this.f8817b));
        }

        @Override // androidx.media3.common.audio.o.b
        public void h(int i6, int i7) {
            int i8 = o.this.f8823h / i7;
            int i9 = o.this.f8817b * i7;
            int i10 = i6 * o.this.f8817b;
            for (int i11 = 0; i11 < i8; i11++) {
                double d7 = 0.0d;
                for (int i12 = 0; i12 < i9; i12++) {
                    d7 += (double) this.f8834b[(i11 * i9) + i10 + i12];
                }
                this.f8833a[i11] = (float) (d7 / ((double) i9));
            }
        }

        @Override // androidx.media3.common.audio.o.b
        public int i(int i6, int i7, int i8) {
            return s(this.f8834b, i6, i7, i8);
        }

        @Override // androidx.media3.common.audio.o.b
        public void j(int i6, int i7, int i8, int i9, int i10) {
            float[] fArr = this.f8835c;
            float[] fArr2 = this.f8834b;
            x(i6, i7, fArr, i8, fArr2, i9, fArr2, i10);
        }

        @Override // androidx.media3.common.audio.o.b
        public int k(int i6, int i7, int i8) {
            return s(this.f8833a, i6, i7, i8);
        }

        @Override // androidx.media3.common.audio.o.b
        public void l(int i6, long j6, long j7) {
            int i7 = 0;
            while (i7 < o.this.f8817b) {
                a aVar = this;
                this.f8835c[(o.this.f8826k * o.this.f8817b) + i7] = aVar.w(this.f8836d, (o.this.f8817b * i6) + i7, j6, j7);
                i7++;
                this = aVar;
            }
        }

        @Override // androidx.media3.common.audio.o.b
        public void m() {
            this.f8839g = this.f8837e;
        }

        @Override // androidx.media3.common.audio.o.b
        public void p(ByteBuffer byteBuffer, int i6) {
            byteBuffer.asFloatBuffer().get(this.f8834b, o.this.f8825j * o.this.f8817b, i6 / f());
            byteBuffer.position(byteBuffer.position() + i6);
        }

        @Override // androidx.media3.common.audio.o.b
        public void q(int i6) {
            this.f8836d = r(this.f8836d, o.this.f8827l, i6);
        }

        @Override // androidx.media3.common.audio.o.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public float[] e() {
            return this.f8834b;
        }

        @Override // androidx.media3.common.audio.o.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public float[] n() {
            return this.f8835c;
        }

        @Override // androidx.media3.common.audio.o.b
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public float[] o() {
            return this.f8836d;
        }
    }

    private interface b<T> {
        void a(int i6, int i7);

        void b(int i6);

        boolean c();

        void d(int i6);

        T e();

        int f();

        void flush();

        void g(ByteBuffer byteBuffer, int i6);

        void h(int i6, int i7);

        int i(int i6, int i7, int i8);

        void j(int i6, int i7, int i8, int i9, int i10);

        int k(int i6, int i7, int i8);

        void l(int i6, long j6, long j7);

        void m();

        T n();

        T o();

        void p(ByteBuffer byteBuffer, int i6);

        void q(int i6);
    }

    private final class c implements b<short[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final short[] f8841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private short[] f8842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private short[] f8843c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private short[] f8844d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f8845e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f8846f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f8847g;

        c() {
            this.f8841a = new short[o.this.f8823h];
            this.f8842b = new short[o.this.f8823h * o.this.f8817b];
            this.f8843c = new short[o.this.f8823h * o.this.f8817b];
            this.f8844d = new short[o.this.f8823h * o.this.f8817b];
        }

        private short[] r(short[] sArr, int i6, int i7) {
            int length = sArr.length / o.this.f8817b;
            return i6 + i7 <= length ? sArr : Arrays.copyOf(sArr, (((length * 3) / 2) + i7) * o.this.f8817b);
        }

        private int s(short[] sArr, int i6, int i7, int i8) {
            int i9 = i6 * o.this.f8817b;
            int i10 = 255;
            int i11 = 1;
            int i12 = 0;
            int i13 = 0;
            while (i7 <= i8) {
                int iAbs = 0;
                for (int i14 = 0; i14 < i7; i14++) {
                    iAbs += Math.abs(sArr[i9 + i14] - sArr[(i9 + i7) + i14]);
                }
                if (iAbs * i12 < i11 * i7) {
                    i12 = i7;
                    i11 = iAbs;
                }
                if (iAbs * i10 > i13 * i7) {
                    i10 = i7;
                    i13 = iAbs;
                }
                i7++;
            }
            this.f8845e = i11 / i12;
            this.f8846f = i13 / i10;
            return i12;
        }

        private short w(short[] sArr, int i6, long j6, long j7) {
            short s6 = sArr[i6];
            short s7 = sArr[i6 + o.this.f8817b];
            long j8 = ((long) o.this.f8829n) * j6;
            long j9 = ((long) o.this.f8828m) * j7;
            long j10 = ((long) (o.this.f8828m + 1)) * j7;
            long j11 = j10 - j8;
            long j12 = j10 - j9;
            return (short) (((((long) s6) * j11) + ((j12 - j11) * ((long) s7))) / j12);
        }

        private void x(int i6, int i7, short[] sArr, int i8, short[] sArr2, int i9, short[] sArr3, int i10) {
            for (int i11 = 0; i11 < i7; i11++) {
                int i12 = (i8 * i7) + i11;
                int i13 = (i10 * i7) + i11;
                int i14 = (i9 * i7) + i11;
                for (int i15 = 0; i15 < i6; i15++) {
                    sArr[i12] = (short) (((sArr2[i14] * (i6 - i15)) + (sArr3[i13] * i15)) / i6);
                    i12 += i7;
                    i14 += i7;
                    i13 += i7;
                }
            }
        }

        @Override // androidx.media3.common.audio.o.b
        public void a(int i6, int i7) {
            for (int i8 = 0; i8 < o.this.f8817b * i7; i8++) {
                this.f8842b[i6 + i8] = 0;
            }
        }

        @Override // androidx.media3.common.audio.o.b
        public void b(int i6) {
            this.f8843c = r(this.f8843c, o.this.f8826k, i6);
        }

        @Override // androidx.media3.common.audio.o.b
        public boolean c() {
            if (this.f8845e == 0 || o.this.f8831p == 0) {
                return false;
            }
            int i6 = this.f8846f;
            int i7 = this.f8845e;
            return i6 <= i7 * 3 && i7 * 2 > this.f8847g * 3;
        }

        @Override // androidx.media3.common.audio.o.b
        public void d(int i6) {
            this.f8842b = r(this.f8842b, o.this.f8825j, i6);
        }

        @Override // androidx.media3.common.audio.o.b
        public int f() {
            return 2;
        }

        @Override // androidx.media3.common.audio.o.b
        public void flush() {
            this.f8847g = 0;
            this.f8845e = 0;
            this.f8846f = 0;
        }

        @Override // androidx.media3.common.audio.o.b
        public void g(ByteBuffer byteBuffer, int i6) {
            byteBuffer.asShortBuffer().put(this.f8843c, 0, o.this.f8817b * i6);
            byteBuffer.position(byteBuffer.position() + (i6 * f() * o.this.f8817b));
        }

        @Override // androidx.media3.common.audio.o.b
        public void h(int i6, int i7) {
            short[] sArr = this.f8842b;
            int i8 = o.this.f8823h / i7;
            int i9 = o.this.f8817b * i7;
            int i10 = i6 * o.this.f8817b;
            for (int i11 = 0; i11 < i8; i11++) {
                int i12 = 0;
                for (int i13 = 0; i13 < i9; i13++) {
                    i12 += sArr[(i11 * i9) + i10 + i13];
                }
                this.f8841a[i11] = (short) (i12 / i9);
            }
        }

        @Override // androidx.media3.common.audio.o.b
        public int i(int i6, int i7, int i8) {
            return s(this.f8842b, i6, i7, i8);
        }

        @Override // androidx.media3.common.audio.o.b
        public void j(int i6, int i7, int i8, int i9, int i10) {
            short[] sArr = this.f8843c;
            short[] sArr2 = this.f8842b;
            x(i6, i7, sArr, i8, sArr2, i9, sArr2, i10);
        }

        @Override // androidx.media3.common.audio.o.b
        public int k(int i6, int i7, int i8) {
            return s(this.f8841a, i6, i7, i8);
        }

        @Override // androidx.media3.common.audio.o.b
        public void l(int i6, long j6, long j7) {
            int i7 = 0;
            while (i7 < o.this.f8817b) {
                c cVar = this;
                this.f8843c[(o.this.f8826k * o.this.f8817b) + i7] = cVar.w(this.f8844d, (o.this.f8817b * i6) + i7, j6, j7);
                i7++;
                this = cVar;
            }
        }

        @Override // androidx.media3.common.audio.o.b
        public void m() {
            this.f8847g = this.f8845e;
        }

        @Override // androidx.media3.common.audio.o.b
        public void p(ByteBuffer byteBuffer, int i6) {
            byteBuffer.asShortBuffer().get(this.f8842b, o.this.f8825j * o.this.f8817b, i6 / 2);
            byteBuffer.position(byteBuffer.position() + i6);
        }

        @Override // androidx.media3.common.audio.o.b
        public void q(int i6) {
            this.f8844d = r(this.f8844d, o.this.f8827l, i6);
        }

        @Override // androidx.media3.common.audio.o.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public short[] e() {
            return this.f8842b;
        }

        @Override // androidx.media3.common.audio.o.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public short[] n() {
            return this.f8843c;
        }

        @Override // androidx.media3.common.audio.o.b
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public short[] o() {
            return this.f8844d;
        }
    }

    public o(int i6, int i7, float f6, float f7, int i8, boolean z6) {
        this.f8816a = i6;
        this.f8817b = i7;
        this.f8818c = f6;
        this.f8819d = f7;
        this.f8820e = i6 / i8;
        this.f8821f = i6 / 400;
        int i9 = i6 / 65;
        this.f8822g = i9;
        this.f8823h = i9 * 2;
        this.f8824i = z6 ? new a() : new c();
    }

    private void i(float f6, int i6) {
        int i7;
        int i8;
        if (this.f8826k == i6) {
            return;
        }
        int i9 = this.f8816a;
        long j6 = (long) (i9 / f6);
        long j7 = i9;
        while (j6 != 0 && j7 != 0 && j6 % 2 == 0 && j7 % 2 == 0) {
            j6 /= 2;
            j7 /= 2;
        }
        s(i6);
        int i10 = 0;
        while (true) {
            int i11 = this.f8827l;
            if (i10 >= i11 - 1) {
                w(i11 - 1);
                return;
            }
            while (true) {
                i7 = this.f8828m;
                long j8 = ((long) (i7 + 1)) * j6;
                i8 = this.f8829n;
                if (j8 <= ((long) i8) * j7) {
                    break;
                }
                this.f8824i.b(1);
                this.f8824i.l(i10, j7, j6);
                this.f8829n++;
                this.f8826k++;
            }
            int i12 = i7 + 1;
            this.f8828m = i12;
            if (i12 == j7) {
                this.f8828m = 0;
                com.google.common.base.p.y(((long) i8) == j6);
                this.f8829n = 0;
            }
            i10++;
        }
    }

    private void j(double d7) {
        int iY;
        int i6 = this.f8825j;
        if (i6 < this.f8823h) {
            return;
        }
        int i7 = 0;
        do {
            if (this.f8830o > 0) {
                iY = k(i7);
            } else {
                int iM = m(i7);
                iY = d7 > 1.0d ? iM + y(i7, d7, iM) : r(i7, d7, iM);
            }
            i7 += iY;
        } while (this.f8823h + i7 <= i6);
        x(i7);
    }

    private int k(int i6) {
        int iMin = Math.min(this.f8823h, this.f8830o);
        l(i6, iMin);
        this.f8830o -= iMin;
        return iMin;
    }

    private void l(int i6, int i7) {
        this.f8824i.b(i7);
        Object objE = this.f8824i.e();
        int i8 = i6 * this.f8817b;
        Object objN = this.f8824i.n();
        int i9 = this.f8826k;
        int i10 = this.f8817b;
        System.arraycopy(objE, i8, objN, i9 * i10, i10 * i7);
        this.f8826k += i7;
    }

    private int m(int i6) {
        int iK;
        int i7 = this.f8816a;
        int i8 = i7 > 4000 ? i7 / 4000 : 1;
        if (this.f8817b == 1 && i8 == 1) {
            iK = this.f8824i.i(i6, this.f8821f, this.f8822g);
        } else {
            this.f8824i.h(i6, i8);
            int iK2 = this.f8824i.k(0, this.f8821f / i8, this.f8822g / i8);
            if (i8 != 1) {
                int i9 = iK2 * i8;
                int i10 = i8 * 4;
                int i11 = i9 - i10;
                int i12 = i9 + i10;
                int i13 = this.f8821f;
                if (i11 < i13) {
                    i11 = i13;
                }
                int i14 = this.f8822g;
                if (i12 > i14) {
                    i12 = i14;
                }
                if (this.f8817b == 1) {
                    iK = this.f8824i.i(i6, i11, i12);
                } else {
                    this.f8824i.h(i6, 1);
                    iK = this.f8824i.k(0, i11, i12);
                }
            } else {
                iK = iK2;
            }
        }
        int i15 = this.f8824i.c() ? this.f8831p : iK;
        this.f8824i.m();
        this.f8831p = iK;
        return i15;
    }

    private int r(int i6, double d7, int i7) {
        int i8;
        if (d7 < 0.5d) {
            double d8 = ((((double) i7) * d7) / (1.0d - d7)) + this.f8832q;
            int iRound = (int) Math.round(d8);
            this.f8832q = d8 - ((double) iRound);
            i8 = iRound;
        } else {
            double d9 = ((((double) i7) * ((2.0d * d7) - 1.0d)) / (1.0d - d7)) + this.f8832q;
            int iRound2 = (int) Math.round(d9);
            this.f8830o = iRound2;
            this.f8832q = d9 - ((double) iRound2);
            i8 = i7;
        }
        int i9 = i7 + i8;
        this.f8824i.b(i9);
        Object objE = this.f8824i.e();
        int i10 = this.f8817b * i6;
        Object objN = this.f8824i.n();
        int i11 = this.f8826k;
        int i12 = this.f8817b;
        System.arraycopy(objE, i10, objN, i11 * i12, i12 * i7);
        this.f8824i.j(i8, this.f8817b, this.f8826k + i7, i6 + i7, i6);
        this.f8826k += i9;
        return i8;
    }

    private void s(int i6) {
        int i7 = this.f8826k - i6;
        this.f8824i.q(i7);
        Object objN = this.f8824i.n();
        int i8 = this.f8817b * i6;
        Object objO = this.f8824i.o();
        int i9 = this.f8827l;
        int i10 = this.f8817b;
        System.arraycopy(objN, i8, objO, i9 * i10, i10 * i7);
        this.f8826k = i6;
        this.f8827l += i7;
    }

    private void t() {
        int i6 = this.f8826k;
        float f6 = this.f8818c;
        float f7 = this.f8819d;
        double d7 = f6 / f7;
        float f8 = this.f8820e * f7;
        if (d7 > 1.0000100135803223d || d7 < 0.9999899864196777d) {
            j(d7);
        } else {
            l(0, this.f8825j);
            this.f8825j = 0;
        }
        if (f8 != 1.0f) {
            i(f8, i6);
        }
    }

    private void w(int i6) {
        if (i6 == 0) {
            return;
        }
        System.arraycopy(this.f8824i.o(), this.f8817b * i6, this.f8824i.o(), 0, (this.f8827l - i6) * this.f8817b);
        this.f8827l -= i6;
    }

    private void x(int i6) {
        int i7 = this.f8825j - i6;
        System.arraycopy(this.f8824i.e(), i6 * this.f8817b, this.f8824i.e(), 0, this.f8817b * i7);
        this.f8825j = i7;
    }

    private int y(int i6, double d7, int i7) {
        int i8;
        if (d7 >= 2.0d) {
            double d8 = (((double) i7) / (d7 - 1.0d)) + this.f8832q;
            int iRound = (int) Math.round(d8);
            this.f8832q = d8 - ((double) iRound);
            i8 = iRound;
        } else {
            double d9 = ((((double) i7) * (2.0d - d7)) / (d7 - 1.0d)) + this.f8832q;
            int iRound2 = (int) Math.round(d9);
            this.f8830o = iRound2;
            this.f8832q = d9 - ((double) iRound2);
            i8 = i7;
        }
        this.f8824i.b(i8);
        this.f8824i.j(i8, this.f8817b, this.f8826k, i6, i6 + i7);
        this.f8826k += i8;
        return i8;
    }

    public void n() {
        this.f8825j = 0;
        this.f8826k = 0;
        this.f8827l = 0;
        this.f8828m = 0;
        this.f8829n = 0;
        this.f8830o = 0;
        this.f8831p = 0;
        this.f8832q = 0.0d;
        this.f8824i.flush();
    }

    public void o(ByteBuffer byteBuffer) {
        com.google.common.base.p.y(this.f8826k >= 0);
        int iMin = Math.min(byteBuffer.remaining() / (this.f8817b * this.f8824i.f()), this.f8826k);
        this.f8824i.g(byteBuffer, iMin);
        this.f8826k -= iMin;
        System.arraycopy(this.f8824i.n(), iMin * this.f8817b, this.f8824i.n(), 0, this.f8826k * this.f8817b);
    }

    public int p() {
        com.google.common.base.p.y(this.f8826k >= 0);
        return this.f8826k * this.f8817b * this.f8824i.f();
    }

    public int q() {
        return this.f8825j * this.f8817b * this.f8824i.f();
    }

    public void u() {
        int i6 = this.f8825j;
        float f6 = this.f8818c;
        float f7 = this.f8819d;
        double d7 = f6 / f7;
        double d8 = this.f8820e * f7;
        int i7 = this.f8830o;
        int i8 = this.f8826k + ((int) ((((((((double) (i6 - i7)) / d7) + ((double) i7)) + this.f8832q) + ((double) this.f8827l)) / d8) + 0.5d));
        this.f8832q = 0.0d;
        this.f8824i.d((this.f8823h * 2) + i6);
        this.f8824i.a(i6 * this.f8817b, this.f8823h * 2);
        this.f8825j += this.f8823h * 2;
        t();
        if (this.f8826k > i8) {
            this.f8826k = Math.max(i8, 0);
        }
        this.f8825j = 0;
        this.f8830o = 0;
        this.f8827l = 0;
    }

    public void v(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        int iF = iRemaining / (this.f8817b * this.f8824i.f());
        this.f8824i.d(iF);
        this.f8824i.p(byteBuffer, iRemaining);
        this.f8825j += iF;
        t();
    }
}
