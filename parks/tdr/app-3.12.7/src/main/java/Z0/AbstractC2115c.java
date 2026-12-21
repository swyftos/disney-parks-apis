package Z0;

import J0.F;
import M0.C1466a;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: Z0.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseTrackSelection.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class AbstractC2115c implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final F f13931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f13932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int[] f13933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f13934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final J0.r[] f13935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long[] f13936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f13937g;

    public AbstractC2115c(F f10, int[] iArr, int i10) {
        int i11 = 0;
        C1466a.g(iArr.length > 0);
        this.f13934d = i10;
        this.f13931a = (F) C1466a.e(f10);
        int length = iArr.length;
        this.f13932b = length;
        this.f13935e = new J0.r[length];
        for (int i12 = 0; i12 < iArr.length; i12++) {
            this.f13935e[i12] = f10.a(iArr[i12]);
        }
        Arrays.sort(this.f13935e, new Comparator() { // from class: Z0.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC2115c.e((J0.r) obj, (J0.r) obj2);
            }
        });
        this.f13933c = new int[this.f13932b];
        while (true) {
            int i13 = this.f13932b;
            if (i11 >= i13) {
                this.f13936f = new long[i13];
                return;
            } else {
                this.f13933c[i11] = f10.b(this.f13935e[i11]);
                i11++;
            }
        }
    }

    public static /* synthetic */ int e(J0.r rVar, J0.r rVar2) {
        return rVar2.f3458i - rVar.f3458i;
    }

    @Override // Z0.A
    public final J0.r a(int i10) {
        return this.f13935e[i10];
    }

    @Override // Z0.A
    public final int b(int i10) {
        return this.f13933c[i10];
    }

    @Override // Z0.A
    public final int c(int i10) {
        for (int i11 = 0; i11 < this.f13932b; i11++) {
            if (this.f13933c[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    @Override // Z0.A
    public final F d() {
        return this.f13931a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AbstractC2115c abstractC2115c = (AbstractC2115c) obj;
            if (this.f13931a.equals(abstractC2115c.f13931a) && Arrays.equals(this.f13933c, abstractC2115c.f13933c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f13937g == 0) {
            this.f13937g = (System.identityHashCode(this.f13931a) * 31) + Arrays.hashCode(this.f13933c);
        }
        return this.f13937g;
    }

    @Override // Z0.A
    public final int length() {
        return this.f13933c.length;
    }

    @Override // Z0.x
    public final int m() {
        return this.f13933c[h()];
    }

    @Override // Z0.x
    public final J0.r n() {
        return this.f13935e[h()];
    }

    @Override // Z0.x
    public void g() {
    }

    @Override // Z0.x
    public void l() {
    }

    @Override // Z0.x
    public void i(float f10) {
    }
}
