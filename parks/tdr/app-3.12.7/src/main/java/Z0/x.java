package Z0;

import J0.E;
import J0.F;

/* JADX INFO: compiled from: ExoTrackSelection.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface x extends A {

    /* JADX INFO: compiled from: ExoTrackSelection.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final F f14074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f14075b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f14076c;

        public a(F f10, int... iArr) {
            this(f10, iArr, 0);
        }

        public a(F f10, int[] iArr, int i10) {
            if (iArr.length == 0) {
                M0.m.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.f14074a = f10;
            this.f14075b = iArr;
            this.f14076c = i10;
        }
    }

    /* JADX INFO: compiled from: ExoTrackSelection.java */
    public interface b {
        x[] a(a[] aVarArr, p002a1.d dVar, androidx.media3.exoplayer.source.r.b bVar, E e10);
    }

    void g();

    int h();

    void i(float f10);

    void l();

    int m();

    J0.r n();

    default void j() {
    }

    default void o() {
    }

    default void k(boolean z10) {
    }
}
