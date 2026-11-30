package f6;

import com.google.common.collect.p0;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class k0 {
    public static final k0 j = new b().i();
    public final p0<Integer> a;
    public final Double b;
    public final Double c;
    public final boolean d;

    @Deprecated
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public static final class b {
        private Double b;
        private Double c;
        private p0<Integer> a = p0.z(1, 5);
        private boolean d = true;
        private boolean e = true;
        private boolean f = true;
        private boolean g = true;
        private boolean h = true;

        public k0 i() {
            return new k0(this);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.a.equals(k0Var.a) && this.f == k0Var.f && this.i == k0Var.i && Objects.equals(this.b, k0Var.b) && Objects.equals(this.c, k0Var.c) && this.d == k0Var.d && this.g == k0Var.g && this.h == k0Var.h;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, this.c, Boolean.valueOf(this.d), Boolean.valueOf(this.f), Boolean.valueOf(this.i), Boolean.valueOf(this.g), Boolean.valueOf(this.h));
    }

    private k0(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = !bVar.e;
        this.f = bVar.e;
        this.i = bVar.f;
        this.g = bVar.g;
        this.h = bVar.h;
    }
}
