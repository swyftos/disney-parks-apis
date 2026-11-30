package l6;

import com.google.common.collect.e1;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c0 {
    public static final c0 j = new b().i();
    public final e1<Integer> a;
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
        private e1<Integer> a = e1.B(1, 5);
        private boolean d = true;
        private boolean e = true;
        private boolean f = true;
        private boolean g = true;
        private boolean h = true;

        public c0 i() {
            return new c0(this);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.a.equals(c0Var.a) && this.f == c0Var.f && this.i == c0Var.i && Objects.equals(this.b, c0Var.b) && Objects.equals(this.c, c0Var.c) && this.d == c0Var.d && this.g == c0Var.g && this.h == c0Var.h;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, this.c, Boolean.valueOf(this.d), Boolean.valueOf(this.f), Boolean.valueOf(this.i), Boolean.valueOf(this.g), Boolean.valueOf(this.h));
    }

    private c0(b bVar) {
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
