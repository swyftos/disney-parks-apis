package ac0;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class e extends x {
    private final Integer a;
    private final Integer b;
    private final c c;
    private final c d;
    private final Integer e;
    private final Integer f;

    public static final class b {
        private Integer a = null;
        private Integer b = null;
        private c c = null;
        private c d = null;
        private Integer e = null;
        private Integer f = null;

        public e a() throws GeneralSecurityException {
            if (this.a == null) {
                throw new GeneralSecurityException("keySizeBytes needs to be set");
            }
            Integer num = this.b;
            if (num == null) {
                throw new GeneralSecurityException("derivedKeySizeBytes needs to be set");
            }
            if (this.c == null) {
                throw new GeneralSecurityException("hkdfHashType needs to be set");
            }
            if (this.d == null) {
                throw new GeneralSecurityException("hmacHashType needs to be set");
            }
            if (this.e == null) {
                throw new GeneralSecurityException("hmacTagSizeBytes needs to be set");
            }
            if (this.f == null) {
                throw new GeneralSecurityException("ciphertextSegmentSizeBytes needs to be set");
            }
            if (num.intValue() != 16 && this.b.intValue() != 32) {
                throw new GeneralSecurityException("derivedKeySizeBytes needs to be 16 or 32, not " + this.b);
            }
            if (this.a.intValue() < this.b.intValue()) {
                throw new GeneralSecurityException("keySizeBytes needs to be at least derivedKeySizeBytes, i.e., " + this.b);
            }
            if (this.f.intValue() <= this.b.intValue() + this.e.intValue() + 8) {
                throw new GeneralSecurityException("ciphertextSegmentSizeBytes needs to be at least derivedKeySizeBytes + hmacTagSizeBytes + 9, i.e., " + (this.b.intValue() + this.e.intValue() + 9));
            }
            c cVar = this.d;
            int i = cVar != c.c ? cVar == c.b ? 20 : 0 : 32;
            if (cVar == c.d) {
                i = 64;
            }
            if (this.e.intValue() >= 10 && this.e.intValue() <= i) {
                return new e(this.a, this.b, this.c, this.d, this.e, this.f);
            }
            throw new GeneralSecurityException("hmacTagSize must be in range [10, " + i + "], but is " + this.e);
        }

        public b b(int i) {
            this.f = Integer.valueOf(i);
            return this;
        }

        public b c(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        public b d(c cVar) {
            this.c = cVar;
            return this;
        }

        public b e(c cVar) {
            this.d = cVar;
            return this;
        }

        public b f(Integer num) {
            this.e = num;
            return this;
        }

        public b g(int i) {
            this.a = Integer.valueOf(i);
            return this;
        }
    }

    public static final class c {
        public static final c b = new c("SHA1");
        public static final c c = new c("SHA256");
        public static final c d = new c("SHA512");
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

    public int c() {
        return this.f.intValue();
    }

    public int d() {
        return this.b.intValue();
    }

    public c e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return eVar.h() == h() && eVar.d() == d() && eVar.e() == e() && eVar.f() == f() && eVar.g() == g() && eVar.c() == c();
    }

    public c f() {
        return this.d;
    }

    public int g() {
        return this.e.intValue();
    }

    public int h() {
        return this.a.intValue();
    }

    public int hashCode() {
        return Objects.hash(e.class, this.a, this.b, this.c, this.d, this.e, this.f);
    }

    public String toString() {
        return "AesCtrHmacStreaming Parameters (IKM size: " + this.a + ", " + this.b + "-byte AES key, " + this.c + " for HKDF, " + this.c + " for HMAC, " + this.e + "-byte tags, " + this.f + "-byte ciphertexts)";
    }

    private e(Integer num, Integer num2, c cVar, c cVar2, Integer num3, Integer num4) {
        this.a = num;
        this.b = num2;
        this.c = cVar;
        this.d = cVar2;
        this.e = num3;
        this.f = num4;
    }
}
