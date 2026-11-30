package wb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class i extends p {
    private final n a;
    private final dc0.b b;
    private final dc0.a c;
    private final Integer d;

    public static class b {
        private n a;
        private dc0.b b;
        private Integer c;

        private dc0.a b() {
            if (this.a.g() == n.d.e) {
                return com.google.crypto.tink.internal.x.a;
            }
            if (this.a.g() == n.d.d || this.a.g() == n.d.c) {
                return com.google.crypto.tink.internal.x.a(this.c.intValue());
            }
            if (this.a.g() == n.d.b) {
                return com.google.crypto.tink.internal.x.b(this.c.intValue());
            }
            throw new IllegalStateException("Unknown HmacParameters.Variant: " + this.a.g());
        }

        public i a() throws GeneralSecurityException {
            n nVar = this.a;
            if (nVar == null || this.b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (nVar.e() != this.b.c()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.a.a() && this.c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.a.a() && this.c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new i(this.a, this.b, b(), this.c);
        }

        public b c(Integer num) {
            this.c = num;
            return this;
        }

        public b d(dc0.b bVar) {
            this.b = bVar;
            return this;
        }

        public b e(n nVar) {
            this.a = nVar;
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

    @Override // wb0.p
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
    public n a() {
        return this.a;
    }

    private i(n nVar, dc0.b bVar, dc0.a aVar, Integer num) {
        this.a = nVar;
        this.b = bVar;
        this.c = aVar;
        this.d = num;
    }
}
