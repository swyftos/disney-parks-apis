package Y0;

import K0.F;
import N0.G;
import v5.z;

/* JADX INFO: compiled from: TrackGroupArray.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final v f5324d = new v(new F[0]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f5325e = G.y0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v5.t<F> f5327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5328c;

    public v(F... fArr) {
        this.f5327b = v5.t.w(fArr);
        this.f5326a = fArr.length;
        e();
    }

    private void e() {
        int i5 = 0;
        while (i5 < this.f5327b.size()) {
            int i6 = i5 + 1;
            for (int i7 = i6; i7 < this.f5327b.size(); i7++) {
                if (((F) this.f5327b.get(i5)).equals(this.f5327b.get(i7))) {
                    N0.m.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i5 = i6;
        }
    }

    public F b(int i5) {
        return (F) this.f5327b.get(i5);
    }

    public v5.t<Integer> c() {
        return v5.t.v(z.i(this.f5327b, new u5.g() { // from class: Y0.u
            public final Object apply(Object obj) {
                return Integer.valueOf(((F) obj).f1613c);
            }
        }));
    }

    public int d(F f5) {
        int iIndexOf = this.f5327b.indexOf(f5);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && v.class == obj.getClass()) {
            v vVar = (v) obj;
            if (this.f5326a == vVar.f5326a && this.f5327b.equals(vVar.f5327b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f5328c == 0) {
            this.f5328c = this.f5327b.hashCode();
        }
        return this.f5328c;
    }
}
