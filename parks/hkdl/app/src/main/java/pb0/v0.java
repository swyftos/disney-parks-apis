package pb0;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class v0 extends pb0.d {
    private final d a;
    private final String b;
    private final c c;
    private final pb0.d d;

    public static class b {
        private d a;
        private String b;
        private c c;
        private pb0.d d;

        private static boolean b(c cVar, pb0.d dVar) {
            if (cVar.equals(c.b) && (dVar instanceof v)) {
                return true;
            }
            if (cVar.equals(c.d) && (dVar instanceof f0)) {
                return true;
            }
            if (cVar.equals(c.c) && (dVar instanceof u1)) {
                return true;
            }
            if (cVar.equals(c.e) && (dVar instanceof l)) {
                return true;
            }
            if (cVar.equals(c.f) && (dVar instanceof q)) {
                return true;
            }
            return cVar.equals(c.g) && (dVar instanceof a0);
        }

        public v0 a() throws GeneralSecurityException {
            if (this.a == null) {
                this.a = d.c;
            }
            if (this.b == null) {
                throw new GeneralSecurityException("kekUri must be set");
            }
            if (this.c == null) {
                throw new GeneralSecurityException("dekParsingStrategy must be set");
            }
            pb0.d dVar = this.d;
            if (dVar == null) {
                throw new GeneralSecurityException("dekParametersForNewKeys must be set");
            }
            if (dVar.a()) {
                throw new GeneralSecurityException("dekParametersForNewKeys must not have ID Requirements");
            }
            if (b(this.c, this.d)) {
                return new v0(this.a, this.b, this.c, this.d);
            }
            throw new GeneralSecurityException("Cannot use parsing strategy " + this.c.toString() + " when new keys are picked according to " + this.d + ".");
        }

        public b c(pb0.d dVar) {
            this.d = dVar;
            return this;
        }

        public b d(c cVar) {
            this.c = cVar;
            return this;
        }

        public b e(String str) {
            this.b = str;
            return this;
        }

        public b f(d dVar) {
            this.a = dVar;
            return this;
        }

        private b() {
        }
    }

    public static final class c {
        public static final c b = new c("ASSUME_AES_GCM");
        public static final c c = new c("ASSUME_XCHACHA20POLY1305");
        public static final c d = new c("ASSUME_CHACHA20POLY1305");
        public static final c e = new c("ASSUME_AES_CTR_HMAC");
        public static final c f = new c("ASSUME_AES_EAX");
        public static final c g = new c("ASSUME_AES_GCM_SIV");
        private final String a;

        private c(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    public static final class d {
        public static final d b = new d("TINK");
        public static final d c = new d("NO_PREFIX");
        private final String a;

        private d(String str) {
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
        return this.a != d.c;
    }

    public pb0.d c() {
        return this.d;
    }

    public String d() {
        return this.b;
    }

    public d e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return v0Var.c.equals(this.c) && v0Var.d.equals(this.d) && v0Var.b.equals(this.b) && v0Var.a.equals(this.a);
    }

    public int hashCode() {
        return Objects.hash(v0.class, this.b, this.c, this.d, this.a);
    }

    public String toString() {
        return "LegacyKmsEnvelopeAead Parameters (kekUri: " + this.b + ", dekParsingStrategy: " + this.c + ", dekParametersForNewKeys: " + this.d + ", variant: " + this.a + ")";
    }

    private v0(d dVar, String str, c cVar, pb0.d dVar2) {
        this.a = dVar;
        this.b = str;
        this.c = cVar;
        this.d = dVar2;
    }
}
