package c7;

import android.util.Range;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class v {
    private long a;
    private long b;
    private double c;
    private Range<Double> d;

    public v(float f) {
        com.google.common.base.p.d(f > 0.0f);
        Range<Double> range = new Range<>(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) f)));
        this.d = range;
        this.c = ((Double) range.getUpper()).doubleValue();
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }

    private double a(long j, long j2) {
        long j3 = this.a;
        if (j3 != -9223372036854775807L) {
            long j4 = this.b;
            if (j4 != -9223372036854775807L && j != j3) {
                return (j2 - j4) / (j - j3);
            }
        }
        return ((Double) this.d.getUpper()).doubleValue();
    }

    private void f(double d) {
        this.c = (this.c * 0.800000011920929d) + (d * 0.20000000298023224d);
    }

    public void b(long j, long j2) {
        com.google.common.base.p.d(j != -9223372036854775807L);
        com.google.common.base.p.d(j2 != -9223372036854775807L);
        f(((Double) this.d.clamp(Double.valueOf(a(j, j2)))).doubleValue());
        this.a = j;
        this.b = j2;
    }

    public long c(long j) {
        long j2 = this.a;
        if (j2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (long) (this.b + ((j - j2) * this.c));
    }

    public void d() {
        this.c = ((Double) this.d.getUpper()).doubleValue();
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }

    public void e(float f) {
        com.google.common.base.p.d(f > 0.0f);
        this.d = new Range<>(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) f)));
        d();
    }
}
