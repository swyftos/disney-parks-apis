package pb0;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class p1 extends d {
    private final a a;
    private final int b;

    public static final class a {
        public static final a b = new a("TINK");
        public static final a c = new a("NO_PREFIX");
        private final String a;

        private a(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    private p1(a aVar, int i) {
        this.a = aVar;
        this.b = i;
    }

    public static p1 b(a aVar, int i) throws GeneralSecurityException {
        if (i < 8 || i > 12) {
            throw new GeneralSecurityException("Salt size must be between 8 and 12 bytes");
        }
        return new p1(aVar, i);
    }

    @Override // ob0.t
    public boolean a() {
        return this.a != a.c;
    }

    public int c() {
        return this.b;
    }

    public a d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        return p1Var.d() == d() && p1Var.c() == c();
    }

    public int hashCode() {
        return Objects.hash(p1.class, this.a, Integer.valueOf(this.b));
    }

    public String toString() {
        return "X-AES-GCM Parameters (variant: " + this.a + "salt_size_bytes: " + this.b + ")";
    }
}
