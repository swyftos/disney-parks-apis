package l6;

import com.google.common.collect.h1;
import java.util.Objects;

/* JADX INFO: loaded from: classes13.dex */
public final class e0 {
    public static final e0 j = new b().i();
    public final h1<Integer> a;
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
        private h1<Integer> a = h1.A(1, 5);
        private boolean d = true;
        private boolean e = true;
        private boolean f = true;
        private boolean g = true;
        private boolean h = true;

        public e0 i() {
            return new e0(this);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.a.equals(e0Var.a) && this.f == e0Var.f && this.i == e0Var.i && Objects.equals(this.b, e0Var.b) && Objects.equals(this.c, e0Var.c) && this.d == e0Var.d && this.g == e0Var.g && this.h == e0Var.h;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, this.c, Boolean.valueOf(this.d), Boolean.valueOf(this.f), Boolean.valueOf(this.i), Boolean.valueOf(this.g), Boolean.valueOf(this.h));
    }

    private e0(b bVar) {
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
