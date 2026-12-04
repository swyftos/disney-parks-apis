package p023e1;

/* JADX INFO: renamed from: e1.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConstantBitrateSeekMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1153h implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f17108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f17109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f17111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f17112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f17113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f17114g;

    public C1153h(long j5, long j6, int i5, int i6, boolean z4) {
        this.f17108a = j5;
        this.f17109b = j6;
        this.f17110c = i6 == -1 ? 1 : i6;
        this.f17112e = i5;
        this.f17114g = z4;
        if (j5 == -1) {
            this.f17111d = -1L;
            this.f17113f = -9223372036854775807L;
        } else {
            this.f17111d = j5 - j6;
            this.f17113f = c(j5, j6, i5);
        }
    }

    private long a(long j5) {
        long j6 = (j5 * ((long) this.f17112e)) / 8000000;
        int i5 = this.f17110c;
        long jMin = (j6 / ((long) i5)) * ((long) i5);
        long j7 = this.f17111d;
        if (j7 != -1) {
            jMin = Math.min(jMin, j7 - ((long) i5));
        }
        return this.f17109b + Math.max(jMin, 0L);
    }

    private static long c(long j5, long j6, int i5) {
        return (Math.max(0L, j5 - j6) * 8000000) / ((long) i5);
    }

    public long b(long j5) {
        return c(j5, this.f17109b, this.f17112e);
    }

    @Override // p023e1.J
    public J.a d(long j5) {
        if (this.f17111d == -1 && !this.f17114g) {
            return new J.a(new K(0L, this.f17109b));
        }
        long jA = a(j5);
        long jB = b(jA);
        K k5 = new K(jB, jA);
        if (this.f17111d != -1 && jB < j5) {
            int i5 = this.f17110c;
            if (((long) i5) + jA < this.f17108a) {
                long j6 = jA + ((long) i5);
                return new J.a(k5, new K(b(j6), j6));
            }
        }
        return new J.a(k5);
    }

    @Override // p023e1.J
    public boolean i() {
        return this.f17111d != -1 || this.f17114g;
    }

    @Override // p023e1.J
    public long m() {
        return this.f17113f;
    }
}
