package x5;

import java.util.Arrays;
import java.util.List;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h0 f23135b = new h0(com.google.common.collect.j0.w());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f23136c = t0.F0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.common.collect.j0<a> f23137a;

    public static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f23138f = t0.F0(0);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f23139g = t0.F0(1);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f23140h = t0.F0(3);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f23141i = t0.F0(4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e0 f23143b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f23144c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f23145d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean[] f23146e;

        public a(e0 e0Var, boolean z6, int[] iArr, boolean[] zArr) {
            int i6 = e0Var.f23015a;
            this.f23142a = i6;
            boolean z7 = false;
            com.google.common.base.p.d(i6 == iArr.length && i6 == zArr.length);
            this.f23143b = e0Var;
            if (z6 && i6 > 1) {
                z7 = true;
            }
            this.f23144c = z7;
            this.f23145d = (int[]) iArr.clone();
            this.f23146e = (boolean[]) zArr.clone();
        }

        public e0 a() {
            return this.f23143b;
        }

        public androidx.media3.common.a b(int i6) {
            return this.f23143b.a(i6);
        }

        public int c(int i6) {
            return this.f23145d[i6];
        }

        public int d() {
            return this.f23143b.f23017c;
        }

        public boolean e() {
            return this.f23144c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f23144c == aVar.f23144c && this.f23143b.equals(aVar.f23143b) && Arrays.equals(this.f23145d, aVar.f23145d) && Arrays.equals(this.f23146e, aVar.f23146e)) {
                    return true;
                }
            }
            return false;
        }

        public boolean f() {
            return com.google.common.primitives.a.a(this.f23146e, true);
        }

        public boolean g(boolean z6) {
            for (int i6 = 0; i6 < this.f23145d.length; i6++) {
                if (j(i6, z6)) {
                    return true;
                }
            }
            return false;
        }

        public boolean h(int i6) {
            return this.f23146e[i6];
        }

        public int hashCode() {
            return (((((this.f23143b.hashCode() * 31) + (this.f23144c ? 1 : 0)) * 31) + Arrays.hashCode(this.f23145d)) * 31) + Arrays.hashCode(this.f23146e);
        }

        public boolean i(int i6) {
            return j(i6, false);
        }

        public boolean j(int i6, boolean z6) {
            int i7 = this.f23145d[i6];
            if (i7 != 4) {
                return z6 && i7 == 3;
            }
            return true;
        }
    }

    public h0(List<a> list) {
        this.f23137a = com.google.common.collect.j0.q(list);
    }

    public com.google.common.collect.j0<a> a() {
        return this.f23137a;
    }

    public boolean b() {
        return this.f23137a.isEmpty();
    }

    public boolean c(int i6) {
        for (int i7 = 0; i7 < this.f23137a.size(); i7++) {
            a aVar = (a) this.f23137a.get(i7);
            if (aVar.f() && aVar.d() == i6) {
                return true;
            }
        }
        return false;
    }

    public boolean d(int i6) {
        return e(i6, false);
    }

    public boolean e(int i6, boolean z6) {
        for (int i7 = 0; i7 < this.f23137a.size(); i7++) {
            if (((a) this.f23137a.get(i7)).d() == i6 && ((a) this.f23137a.get(i7)).g(z6)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h0.class != obj.getClass()) {
            return false;
        }
        return this.f23137a.equals(((h0) obj).f23137a);
    }

    public int hashCode() {
        return this.f23137a.hashCode();
    }
}
