package oa0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class g extends oa0.b {
    private final l a;
    private final cb0.b b;
    private final cb0.b c;
    private final cb0.a d;
    private final Integer e;

    public static class b {
        private l a;
        private cb0.b b;
        private cb0.b c;
        private Integer d;

        private cb0.a b() {
            if (this.a.h() == l.d.d) {
                return com.google.crypto.tink.internal.x.a;
            }
            if (this.a.h() == l.d.c) {
                return com.google.crypto.tink.internal.x.a(this.d.intValue());
            }
            if (this.a.h() == l.d.b) {
                return com.google.crypto.tink.internal.x.b(this.d.intValue());
            }
            throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: " + this.a.h());
        }

        public g a() throws GeneralSecurityException {
            l lVar = this.a;
            if (lVar == null) {
                throw new GeneralSecurityException("Cannot build without parameters");
            }
            if (this.b == null || this.c == null) {
                throw new GeneralSecurityException("Cannot build without key material");
            }
            if (lVar.c() != this.b.c()) {
                throw new GeneralSecurityException("AES key size mismatch");
            }
            if (this.a.e() != this.c.c()) {
                throw new GeneralSecurityException("HMAC key size mismatch");
            }
            if (this.a.a() && this.d == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.a.a() && this.d != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new g(this.a, this.b, this.c, b(), this.d);
        }

        public b c(cb0.b bVar) {
            this.b = bVar;
            return this;
        }

        public b d(cb0.b bVar) {
            this.c = bVar;
            return this;
        }

        public b e(Integer num) {
            this.d = num;
            return this;
        }

        public b f(l lVar) {
            this.a = lVar;
            return this;
        }

        private b() {
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = null;
        }
    }

    public static b c() {
        return new b();
    }

    @Override // oa0.b
    public cb0.a b() {
        return this.d;
    }

    public cb0.b d() {
        return this.b;
    }

    public cb0.b e() {
        return this.c;
    }

    public Integer f() {
        return this.e;
    }

    @Override // na0.g
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public l a() {
        return this.a;
    }

    private g(l lVar, cb0.b bVar, cb0.b bVar2, cb0.a aVar, Integer num) {
        this.a = lVar;
        this.b = bVar;
        this.c = bVar2;
        this.d = aVar;
        this.e = num;
    }
}
