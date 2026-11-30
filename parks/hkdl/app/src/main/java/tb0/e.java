package tb0;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class e extends h {
    private final int a;
    private final c b;

    public static final class b {
        private Integer a;
        private c b;

        public e a() throws GeneralSecurityException {
            Integer num = this.a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.b != null) {
                return new e(num.intValue(), this.b);
            }
            throw new GeneralSecurityException("Variant is not set");
        }

        public b b(int i) throws GeneralSecurityException {
            if (i != 32 && i != 48 && i != 64) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 32-byte, 48-byte and 64-byte AES-SIV keys are supported", Integer.valueOf(i)));
            }
            this.a = Integer.valueOf(i);
            return this;
        }

        public b c(c cVar) {
            this.b = cVar;
            return this;
        }

        private b() {
            this.a = null;
            this.b = c.d;
        }
    }

    public static final class c {
        public static final c b = new c("TINK");
        public static final c c = new c("CRUNCHY");
        public static final c d = new c("NO_PREFIX");
        private final String a;

        private c(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    public static b b() {
        return new b();
    }

    @Override // ob0.t
    public boolean a() {
        return this.b != c.d;
    }

    public int c() {
        return this.a;
    }

    public c d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return eVar.c() == c() && eVar.d() == d();
    }

    public int hashCode() {
        return Objects.hash(e.class, Integer.valueOf(this.a), this.b);
    }

    public String toString() {
        return "AesSiv Parameters (variant: " + this.b + ", " + this.a + "-byte key)";
    }

    private e(int i, c cVar) {
        this.a = i;
        this.b = cVar;
    }
}
