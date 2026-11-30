package e6;

import h6.q0;
import java.util.Objects;

/* JADX INFO: loaded from: classes13.dex */
public final class k {
    public static final k e = new b(0).e();
    private static final String f = q0.F0(0);
    private static final String g = q0.F0(1);
    private static final String h = q0.F0(2);
    private static final String i = q0.F0(3);
    public final int a;
    public final int b;
    public final int c;
    public final String d;

    public static final class b {
        private final int a;
        private int b;
        private int c;
        private String d;

        public b(int i) {
            this.a = i;
        }

        public k e() {
            com.google.common.base.s.d(this.b <= this.c);
            return new k(this);
        }

        public b f(int i) {
            this.c = i;
            return this;
        }

        public b g(int i) {
            this.b = i;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.a == kVar.a && this.b == kVar.b && this.c == kVar.c && Objects.equals(this.d, kVar.d);
    }

    public int hashCode() {
        int i2 = (((((527 + this.a) * 31) + this.b) * 31) + this.c) * 31;
        String str = this.d;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    private k(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
    }
}
