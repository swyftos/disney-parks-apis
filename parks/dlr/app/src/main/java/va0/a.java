package va0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class a extends p {
    private final f a;
    private final cb0.b b;
    private final cb0.a c;
    private final Integer d;

    public static class b {
        private f a;
        private cb0.b b;
        private Integer c;

        private cb0.a b() {
            if (this.a.f() == f.c.e) {
                return com.google.crypto.tink.internal.x.a;
            }
            if (this.a.f() == f.c.d || this.a.f() == f.c.c) {
                return com.google.crypto.tink.internal.x.a(this.c.intValue());
            }
            if (this.a.f() == f.c.b) {
                return com.google.crypto.tink.internal.x.b(this.c.intValue());
            }
            throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: " + this.a.f());
        }

        public a a() throws GeneralSecurityException {
            f fVar = this.a;
            if (fVar == null || this.b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (fVar.d() != this.b.c()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.a.a() && this.c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.a.a() && this.c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new a(this.a, this.b, b(), this.c);
        }

        public b c(cb0.b bVar) throws GeneralSecurityException {
            this.b = bVar;
            return this;
        }

        public b d(Integer num) {
            this.c = num;
            return this;
        }

        public b e(f fVar) {
            this.a = fVar;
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

    @Override // va0.p
    public cb0.a b() {
        return this.c;
    }

    public cb0.b d() {
        return this.b;
    }

    public Integer e() {
        return this.d;
    }

    @Override // na0.g
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public f a() {
        return this.a;
    }

    private a(f fVar, cb0.b bVar, cb0.a aVar, Integer num) {
        this.a = fVar;
        this.b = bVar;
        this.c = aVar;
        this.d = num;
    }
}
