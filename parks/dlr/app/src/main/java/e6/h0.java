package e6;

import com.google.common.collect.v0;
import h6.q0;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class h0 {
    public static final h0 b = new h0(v0.y());
    private static final String c = q0.F0(0);
    private final v0<a> a;

    public static final class a {
        private static final String f = q0.F0(0);
        private static final String g = q0.F0(1);
        private static final String h = q0.F0(3);
        private static final String i = q0.F0(4);
        public final int a;
        private final e0 b;
        private final boolean c;
        private final int[] d;
        private final boolean[] e;

        public a(e0 e0Var, boolean z, int[] iArr, boolean[] zArr) {
            int i2 = e0Var.a;
            this.a = i2;
            boolean z2 = false;
            com.google.common.base.s.d(i2 == iArr.length && i2 == zArr.length);
            this.b = e0Var;
            if (z && i2 > 1) {
                z2 = true;
            }
            this.c = z2;
            this.d = (int[]) iArr.clone();
            this.e = (boolean[]) zArr.clone();
        }

        public e0 a() {
            return this.b;
        }

        public androidx.media3.common.a b(int i2) {
            return this.b.a(i2);
        }

        public int c() {
            return this.b.c;
        }

        public boolean d() {
            return this.c;
        }

        public boolean e() {
            return com.google.common.primitives.a.b(this.e, true);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.c == aVar.c && this.b.equals(aVar.b) && Arrays.equals(this.d, aVar.d) && Arrays.equals(this.e, aVar.e)) {
                    return true;
                }
            }
            return false;
        }

        public boolean f(boolean z) {
            for (int i2 = 0; i2 < this.d.length; i2++) {
                if (i(i2, z)) {
                    return true;
                }
            }
            return false;
        }

        public boolean g(int i2) {
            return this.e[i2];
        }

        public boolean h(int i2) {
            return i(i2, false);
        }

        public int hashCode() {
            return (((((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31) + Arrays.hashCode(this.d)) * 31) + Arrays.hashCode(this.e);
        }

        public boolean i(int i2, boolean z) {
            int i3 = this.d[i2];
            if (i3 != 4) {
                return z && i3 == 3;
            }
            return true;
        }
    }

    public h0(List<a> list) {
        this.a = v0.r(list);
    }

    public v0<a> a() {
        return this.a;
    }

    public boolean b() {
        return this.a.isEmpty();
    }

    public boolean c(int i) {
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            a aVar = (a) this.a.get(i2);
            if (aVar.e() && aVar.c() == i) {
                return true;
            }
        }
        return false;
    }

    public boolean d(int i) {
        return e(i, false);
    }

    public boolean e(int i, boolean z) {
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            if (((a) this.a.get(i2)).c() == i && ((a) this.a.get(i2)).f(z)) {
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
        return this.a.equals(((h0) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
