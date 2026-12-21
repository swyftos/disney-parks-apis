package J0;

import M0.C1466a;

/* JADX INFO: compiled from: FrameInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0889h f3512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f3516e;

    /* JADX INFO: compiled from: FrameInfo.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private C0889h f3517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3518b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3519c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f3520d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f3521e;

        public b(C0889h c0889h, int i10, int i11) {
            this.f3517a = c0889h;
            this.f3518b = i10;
            this.f3519c = i11;
        }

        public s a() {
            return new s(this.f3517a, this.f3518b, this.f3519c, this.f3520d, this.f3521e);
        }

        public b b(float f10) {
            this.f3520d = f10;
            return this;
        }
    }

    private s(C0889h c0889h, int i10, int i11, float f10, long j10) {
        C1466a.b(i10 > 0, "width must be positive, but is: " + i10);
        C1466a.b(i11 > 0, "height must be positive, but is: " + i11);
        this.f3512a = c0889h;
        this.f3513b = i10;
        this.f3514c = i11;
        this.f3515d = f10;
        this.f3516e = j10;
    }
}
