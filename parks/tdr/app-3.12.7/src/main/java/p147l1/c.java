package p147l1;

import java.util.List;

/* JADX INFO: compiled from: MotionPhotoDescription.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f47340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<a> f47341b;

    /* JADX INFO: compiled from: MotionPhotoDescription.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f47342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f47343b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f47344c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f47345d;

        public a(String str, String str2, long j10, long j11) {
            this.f47342a = str;
            this.f47343b = str2;
            this.f47344c = j10;
            this.f47345d = j11;
        }
    }

    public c(long j10, List<a> list) {
        this.f47340a = j10;
        this.f47341b = list;
    }

    public p237s1.a a(long j10) {
        long j11;
        if (this.f47341b.size() < 2) {
            return null;
        }
        long j12 = j10;
        long j13 = -1;
        long j14 = -1;
        long j15 = -1;
        long j16 = -1;
        boolean z10 = false;
        for (int size = this.f47341b.size() - 1; size >= 0; size--) {
            a aVar = this.f47341b.get(size);
            boolean zEquals = "video/mp4".equals(aVar.f47342a) | z10;
            if (size == 0) {
                j12 -= aVar.f47345d;
                j11 = 0;
            } else {
                j11 = j12 - aVar.f47344c;
            }
            long j17 = j11;
            long j18 = j12;
            j12 = j17;
            if (!zEquals || j12 == j18) {
                z10 = zEquals;
            } else {
                j16 = j18 - j12;
                j15 = j12;
                z10 = false;
            }
            if (size == 0) {
                j13 = j12;
                j14 = j18;
            }
        }
        if (j15 == -1 || j16 == -1 || j13 == -1 || j14 == -1) {
            return null;
        }
        return new p237s1.a(j13, j14, this.f47340a, j15, j16);
    }
}
