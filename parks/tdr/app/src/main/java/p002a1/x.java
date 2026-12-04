package p002a1;

import K0.E;
import K0.F;
import N0.m;
import androidx.media3.exoplayer.source.r;
import p008b1.d;

/* JADX INFO: compiled from: ExoTrackSelection.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface x extends A {

    /* JADX INFO: compiled from: ExoTrackSelection.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final F f5613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f5614b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f5615c;

        public a(F f5, int... iArr) {
            this(f5, iArr, 0);
        }

        public a(F f5, int[] iArr, int i5) {
            if (iArr.length == 0) {
                m.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.f5613a = f5;
            this.f5614b = iArr;
            this.f5615c = i5;
        }
    }

    /* JADX INFO: compiled from: ExoTrackSelection.java */
    public interface b {
        x[] a(a[] aVarArr, d dVar, r.b bVar, E e5);
    }

    void g();

    int h();

    void i(float f5);

    void l();

    int m();

    K0.r n();

    default void j() {
    }

    default void o() {
    }

    default void k(boolean z4) {
    }
}
