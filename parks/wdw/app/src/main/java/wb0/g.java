package wb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes34.dex */
public final class g extends wb0.b {
    private final l a;
    private final kc0.b b;
    private final kc0.b c;
    private final kc0.a d;
    private final Integer e;

    public static class b {
        private l a;
        private kc0.b b;
        private kc0.b c;
        private Integer d;

        private kc0.a b() {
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

        public b c(kc0.b bVar) {
            this.b = bVar;
            return this;
        }

        public b d(kc0.b bVar) {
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

    @Override // wb0.b
    public kc0.a b() {
        return this.d;
    }

    public kc0.b d() {
        return this.b;
    }

    public kc0.b e() {
        return this.c;
    }

    public Integer f() {
        return this.e;
    }

    @Override // vb0.g
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public l a() {
        return this.a;
    }

    private g(l lVar, kc0.b bVar, kc0.b bVar2, kc0.a aVar, Integer num) {
        this.a = lVar;
        this.b = bVar;
        this.c = bVar2;
        this.d = aVar;
        this.e = num;
    }
}
