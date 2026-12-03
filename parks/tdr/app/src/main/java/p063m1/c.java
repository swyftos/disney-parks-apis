package p063m1;

import java.util.List;

/* JADX INFO: compiled from: MotionPhotoDescription.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<a> f18219b;

    /* JADX INFO: compiled from: MotionPhotoDescription.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f18220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f18221b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f18222c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f18223d;

        public a(String str, String str2, long j5, long j6) {
            this.f18220a = str;
            this.f18221b = str2;
            this.f18222c = j5;
            this.f18223d = j6;
        }
    }

    public c(long j5, List<a> list) {
        this.f18218a = j5;
        this.f18219b = list;
    }

    public p096t1.a a(long j5) {
        long j6;
        if (this.f18219b.size() < 2) {
            return null;
        }
        long j7 = j5;
        long j8 = -1;
        long j9 = -1;
        long j10 = -1;
        long j11 = -1;
        boolean z4 = false;
        for (int size = this.f18219b.size() - 1; size >= 0; size--) {
            a aVar = this.f18219b.get(size);
            boolean zEquals = "video/mp4".equals(aVar.f18220a) | z4;
            if (size == 0) {
                j7 -= aVar.f18223d;
                j6 = 0;
            } else {
                j6 = j7 - aVar.f18222c;
            }
            long j12 = j6;
            long j13 = j7;
            j7 = j12;
            if (!zEquals || j7 == j13) {
                z4 = zEquals;
            } else {
                j11 = j13 - j7;
                j10 = j7;
                z4 = false;
            }
            if (size == 0) {
                j8 = j7;
                j9 = j13;
            }
        }
        if (j10 == -1 || j11 == -1 || j8 == -1 || j9 == -1) {
            return null;
        }
        return new p096t1.a(j8, j9, this.f18218a, j10, j11);
    }
}
