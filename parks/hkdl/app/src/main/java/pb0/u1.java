package pb0;

import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class u1 extends d {
    private final a a;

    public static final class a {
        public static final a b = new a("TINK");
        public static final a c = new a("CRUNCHY");
        public static final a d = new a("NO_PREFIX");
        private final String a;

        private a(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    private u1(a aVar) {
        this.a = aVar;
    }

    public static u1 b(a aVar) {
        return new u1(aVar);
    }

    @Override // ob0.t
    public boolean a() {
        return this.a != a.d;
    }

    public a c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof u1) && ((u1) obj).c() == c();
    }

    public int hashCode() {
        return Objects.hash(u1.class, this.a);
    }

    public String toString() {
        return "XChaCha20Poly1305 Parameters (variant: " + this.a + ")";
    }
}
