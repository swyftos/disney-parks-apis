package K0;

import N0.C0574a;

/* JADX INFO: compiled from: FrameInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0401h f1957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1961e;

    /* JADX INFO: compiled from: FrameInfo.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private C0401h f1962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f1964c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f1965d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f1966e;

        public b(C0401h c0401h, int i5, int i6) {
            this.f1962a = c0401h;
            this.f1963b = i5;
            this.f1964c = i6;
        }

        public s a() {
            return new s(this.f1962a, this.f1963b, this.f1964c, this.f1965d, this.f1966e);
        }

        public b b(float f5) {
            this.f1965d = f5;
            return this;
        }
    }

    private s(C0401h c0401h, int i5, int i6, float f5, long j5) {
        C0574a.b(i5 > 0, "width must be positive, but is: " + i5);
        C0574a.b(i6 > 0, "height must be positive, but is: " + i6);
        this.f1957a = c0401h;
        this.f1958b = i5;
        this.f1959c = i6;
        this.f1960d = f5;
        this.f1961e = j5;
    }
}
