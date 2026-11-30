package wb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes34.dex */
public final class m extends wb0.b {
    private final q a;
    private final kc0.b b;
    private final kc0.a c;
    private final Integer d;

    public static class b {
        private q a;
        private kc0.b b;
        private Integer c;

        private kc0.a b() {
            if (this.a.f() == q.c.d) {
                return com.google.crypto.tink.internal.x.a;
            }
            if (this.a.f() == q.c.c) {
                return com.google.crypto.tink.internal.x.a(this.c.intValue());
            }
            if (this.a.f() == q.c.b) {
                return com.google.crypto.tink.internal.x.b(this.c.intValue());
            }
            throw new IllegalStateException("Unknown AesEaxParameters.Variant: " + this.a.f());
        }

        public m a() throws GeneralSecurityException {
            q qVar = this.a;
            if (qVar == null || this.b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (qVar.d() != this.b.c()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.a.a() && this.c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.a.a() && this.c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new m(this.a, this.b, b(), this.c);
        }

        public b c(Integer num) {
            this.c = num;
            return this;
        }

        public b d(kc0.b bVar) {
            this.b = bVar;
            return this;
        }

        public b e(q qVar) {
            this.a = qVar;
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

    @Override // wb0.b
    public kc0.a b() {
        return this.c;
    }

    public Integer d() {
        return this.d;
    }

    public kc0.b e() {
        return this.b;
    }

    @Override // vb0.g
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public q a() {
        return this.a;
    }

    private m(q qVar, kc0.b bVar, kc0.a aVar, Integer num) {
        this.a = qVar;
        this.b = bVar;
        this.c = aVar;
        this.d = num;
    }
}
