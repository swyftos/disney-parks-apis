package androidx.media3.exoplayer;

import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class k1 {
    public final long a;
    public final float b;
    public final long c;

    public static final class b {
        private long a;
        private float b;
        private long c;

        public k1 d() {
            return new k1(this);
        }

        public b e(long j) {
            com.google.common.base.p.d(j >= 0 || j == -9223372036854775807L);
            this.c = j;
            return this;
        }

        public b f(long j) {
            this.a = j;
            return this;
        }

        public b g(float f) {
            com.google.common.base.p.d(f > 0.0f || f == -3.4028235E38f);
            this.b = f;
            return this;
        }

        public b() {
            this.a = -9223372036854775807L;
            this.b = -3.4028235E38f;
            this.c = -9223372036854775807L;
        }

        private b(k1 k1Var) {
            this.a = k1Var.a;
            this.b = k1Var.b;
            this.c = k1Var.c;
        }
    }

    public b a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) obj;
        return this.a == k1Var.a && this.b == k1Var.b && this.c == k1Var.c;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }

    private k1(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
    }
}
