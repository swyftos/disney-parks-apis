package pb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class w extends pb0.b {
    private final a0 a;
    private final dc0.b b;
    private final dc0.a c;
    private final Integer d;

    public static class b {
        private a0 a;
        private dc0.b b;
        private Integer c;

        private dc0.a b() {
            if (this.a.d() == a0.c.d) {
                return com.google.crypto.tink.internal.x.a;
            }
            if (this.a.d() == a0.c.c) {
                return com.google.crypto.tink.internal.x.a(this.c.intValue());
            }
            if (this.a.d() == a0.c.b) {
                return com.google.crypto.tink.internal.x.b(this.c.intValue());
            }
            throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: " + this.a.d());
        }

        public w a() throws GeneralSecurityException {
            a0 a0Var = this.a;
            if (a0Var == null || this.b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (a0Var.c() != this.b.c()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.a.a() && this.c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.a.a() && this.c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new w(this.a, this.b, b(), this.c);
        }

        public b c(Integer num) {
            this.c = num;
            return this;
        }

        public b d(dc0.b bVar) {
            this.b = bVar;
            return this;
        }

        public b e(a0 a0Var) {
            this.a = a0Var;
            return this;
        }

        private b() {
            this.a = null;
            this.b = null;
            this.c = null;
        }
    }

    public static b c() {
        return new b();
    }

    @Override // pb0.b
    public dc0.a b() {
        return this.c;
    }

    public Integer d() {
        return this.d;
    }

    public dc0.b e() {
        return this.b;
    }

    @Override // ob0.g
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a0 a() {
        return this.a;
    }

    private w(a0 a0Var, dc0.b bVar, dc0.a aVar, Integer num) {
        this.a = a0Var;
        this.b = bVar;
        this.c = aVar;
        this.d = num;
    }
}
