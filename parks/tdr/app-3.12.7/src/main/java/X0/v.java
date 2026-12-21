package X0;

import J0.F;
import M0.G;
import p267u5.AbstractC5173t;
import p267u5.C5179z;

/* JADX INFO: compiled from: TrackGroupArray.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final v f13081d = new v(new F[0]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f13082e = G.y0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC5173t<F> f13084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13085c;

    public v(F... fArr) {
        this.f13084b = AbstractC5173t.w(fArr);
        this.f13083a = fArr.length;
        e();
    }

    private void e() {
        int i10 = 0;
        while (i10 < this.f13084b.size()) {
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < this.f13084b.size(); i12++) {
                if (this.f13084b.get(i10).equals(this.f13084b.get(i12))) {
                    M0.m.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i10 = i11;
        }
    }

    public F b(int i10) {
        return this.f13084b.get(i10);
    }

    public AbstractC5173t<Integer> c() {
        return AbstractC5173t.v(C5179z.i(this.f13084b, new p254t5.g() { // from class: X0.u
            @Override // p254t5.g
            public final Object apply(Object obj) {
                return Integer.valueOf(((F) obj).f3168c);
            }
        }));
    }

    public int d(F f10) {
        int iIndexOf = this.f13084b.indexOf(f10);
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
            if (this.f13083a == vVar.f13083a && this.f13084b.equals(vVar.f13084b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f13085c == 0) {
            this.f13085c = this.f13084b.hashCode();
        }
        return this.f13085c;
    }
}
