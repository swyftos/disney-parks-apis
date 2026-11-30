package pb0;

import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class o0 extends d {
    private final String a;
    private final a b;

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

    private o0(String str, a aVar) {
        this.a = str;
        this.b = aVar;
    }

    public static o0 b(String str, a aVar) {
        return new o0(str, aVar);
    }

    @Override // ob0.t
    public boolean a() {
        return this.b != a.c;
    }

    public String c() {
        return this.a;
    }

    public a d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return o0Var.a.equals(this.a) && o0Var.b.equals(this.b);
    }

    public int hashCode() {
        return Objects.hash(o0.class, this.a, this.b);
    }

    public String toString() {
        return "LegacyKmsAead Parameters (keyUri: " + this.a + ", variant: " + this.b + ")";
    }
}
