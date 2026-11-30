package ac0;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class j extends x {
    private final Integer a;
    private final Integer b;
    private final c c;
    private final Integer d;

    public static final class b {
        private Integer a = null;
        private Integer b = null;
        private c c = null;
        private Integer d = null;

        public j a() throws GeneralSecurityException {
            if (this.a == null) {
                throw new GeneralSecurityException("keySizeBytes needs to be set");
            }
            Integer num = this.b;
            if (num == null) {
                throw new GeneralSecurityException("derivedAesGcmKeySizeBytes needs to be set");
            }
            if (this.c == null) {
                throw new GeneralSecurityException("hkdfHashType needs to be set");
            }
            if (this.d == null) {
                throw new GeneralSecurityException("ciphertextSegmentSizeBytes needs to be set");
            }
            if (num.intValue() != 16 && this.b.intValue() != 32) {
                throw new GeneralSecurityException("derivedAesGcmKeySizeBytes needs to be 16 or 32, not " + this.b);
            }
            if (this.a.intValue() < this.b.intValue()) {
                throw new GeneralSecurityException("keySizeBytes needs to be at least derivedAesGcmKeySizeBytes, i.e., " + this.b);
            }
            if (this.d.intValue() > this.b.intValue() + 24) {
                return new j(this.a, this.b, this.c, this.d);
            }
            throw new GeneralSecurityException("ciphertextSegmentSizeBytes needs to be at least derivedAesGcmKeySizeBytes + 25, i.e., " + (this.b.intValue() + 25));
        }

        public b b(int i) {
            this.d = Integer.valueOf(i);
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

        public b e(int i) {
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
        return this.d.intValue();
    }

    public int d() {
        return this.b.intValue();
    }

    public c e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return jVar.f() == f() && jVar.d() == d() && jVar.e() == e() && jVar.c() == c();
    }

    public int f() {
        return this.a.intValue();
    }

    public int hashCode() {
        return Objects.hash(j.class, this.a, this.b, this.c, this.d);
    }

    public String toString() {
        return "AesGcmHkdfStreaming Parameters (IKM size: " + this.a + ", " + this.b + "-byte AES GCM key, " + this.c + " for HKDF " + this.d + "-byte ciphertexts)";
    }

    private j(Integer num, Integer num2, c cVar, Integer num3) {
        this.a = num;
        this.b = num2;
        this.c = cVar;
        this.d = num3;
    }
}
