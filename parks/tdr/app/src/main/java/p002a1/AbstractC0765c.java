package p002a1;

import K0.F;
import K0.r;
import N0.C0574a;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: a1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseTrackSelection.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class AbstractC0765c implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final F f5470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f5471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int[] f5472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r[] f5474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long[] f5475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5476g;

    public AbstractC0765c(F f5, int[] iArr, int i5) {
        int i6 = 0;
        C0574a.g(iArr.length > 0);
        this.f5473d = i5;
        this.f5470a = (F) C0574a.e(f5);
        int length = iArr.length;
        this.f5471b = length;
        this.f5474e = new r[length];
        for (int i7 = 0; i7 < iArr.length; i7++) {
            this.f5474e[i7] = f5.a(iArr[i7]);
        }
        Arrays.sort(this.f5474e, new Comparator() { // from class: a1.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC0765c.e((r) obj, (r) obj2);
            }
        });
        this.f5472c = new int[this.f5471b];
        while (true) {
            int i8 = this.f5471b;
            if (i6 >= i8) {
                this.f5475f = new long[i8];
                return;
            } else {
                this.f5472c[i6] = f5.b(this.f5474e[i6]);
                i6++;
            }
        }
    }

    public static /* synthetic */ int e(r rVar, r rVar2) {
        return rVar2.f1903i - rVar.f1903i;
    }

    @Override // p002a1.A
    public final r a(int i5) {
        return this.f5474e[i5];
    }

    @Override // p002a1.A
    public final int b(int i5) {
        return this.f5472c[i5];
    }

    @Override // p002a1.A
    public final int c(int i5) {
        for (int i6 = 0; i6 < this.f5471b; i6++) {
            if (this.f5472c[i6] == i5) {
                return i6;
            }
        }
        return -1;
    }

    @Override // p002a1.A
    public final F d() {
        return this.f5470a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AbstractC0765c abstractC0765c = (AbstractC0765c) obj;
            if (this.f5470a.equals(abstractC0765c.f5470a) && Arrays.equals(this.f5472c, abstractC0765c.f5472c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f5476g == 0) {
            this.f5476g = (System.identityHashCode(this.f5470a) * 31) + Arrays.hashCode(this.f5472c);
        }
        return this.f5476g;
    }

    @Override // p002a1.A
    public final int length() {
        return this.f5472c.length;
    }

    @Override // p002a1.x
    public final int m() {
        return this.f5472c[h()];
    }

    @Override // p002a1.x
    public final r n() {
        return this.f5474e[h()];
    }

    @Override // p002a1.x
    public void g() {
    }

    @Override // p002a1.x
    public void l() {
    }

    @Override // p002a1.x
    public void i(float f5) {
    }
}
