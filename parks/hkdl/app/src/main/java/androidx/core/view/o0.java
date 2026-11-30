package androidx.core.view;

import android.view.MotionEvent;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f7597a = new float[20];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f7598b = new long[20];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f7599c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7600d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7601e = 0;

    o0() {
    }

    private void b() {
        this.f7600d = 0;
        this.f7599c = 0.0f;
    }

    private float e() {
        long[] jArr;
        long j6;
        int i6 = this.f7600d;
        if (i6 < 2) {
            return 0.0f;
        }
        int i7 = this.f7601e;
        int i8 = ((i7 + 20) - (i6 - 1)) % 20;
        long j7 = this.f7598b[i7];
        while (true) {
            jArr = this.f7598b;
            j6 = jArr[i8];
            if (j7 - j6 <= 100) {
                break;
            }
            this.f7600d--;
            i8 = (i8 + 1) % 20;
        }
        int i9 = this.f7600d;
        if (i9 < 2) {
            return 0.0f;
        }
        if (i9 == 2) {
            int i10 = (i8 + 1) % 20;
            long j8 = jArr[i10];
            if (j6 == j8) {
                return 0.0f;
            }
            return this.f7597a[i10] / (j8 - j6);
        }
        float fAbs = 0.0f;
        int i11 = 0;
        for (int i12 = 0; i12 < this.f7600d - 1; i12++) {
            int i13 = i12 + i8;
            long[] jArr2 = this.f7598b;
            long j9 = jArr2[i13 % 20];
            int i14 = (i13 + 1) % 20;
            if (jArr2[i14] != j9) {
                i11++;
                float f6 = f(fAbs);
                float f7 = this.f7597a[i14] / (this.f7598b[i14] - j9);
                fAbs += (f7 - f6) * Math.abs(f7);
                if (i11 == 1) {
                    fAbs *= 0.5f;
                }
            }
        }
        return f(fAbs);
    }

    private static float f(float f6) {
        return (f6 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f6) * 2.0f));
    }

    void a(MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        if (this.f7600d != 0 && eventTime - this.f7598b[this.f7601e] > 40) {
            b();
        }
        int i6 = (this.f7601e + 1) % 20;
        this.f7601e = i6;
        int i7 = this.f7600d;
        if (i7 != 20) {
            this.f7600d = i7 + 1;
        }
        this.f7597a[i6] = motionEvent.getAxisValue(26);
        this.f7598b[this.f7601e] = eventTime;
    }

    void c(int i6, float f6) {
        float fE = e() * i6;
        this.f7599c = fE;
        if (fE < (-Math.abs(f6))) {
            this.f7599c = -Math.abs(f6);
        } else if (this.f7599c > Math.abs(f6)) {
            this.f7599c = Math.abs(f6);
        }
    }

    float d(int i6) {
        if (i6 != 26) {
            return 0.0f;
        }
        return this.f7599c;
    }
}
