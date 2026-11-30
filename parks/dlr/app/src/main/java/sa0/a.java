package sa0;

import com.google.crypto.tink.internal.x;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class a extends g {
    private final e a;
    private final cb0.b b;
    private final cb0.a c;
    private final Integer d;

    public static class b {
        private e a;
        private cb0.b b;
        private Integer c;

        private cb0.a b() {
            if (this.a.d() == e.c.d) {
                return x.a;
            }
            if (this.a.d() == e.c.c) {
                return x.a(this.c.intValue());
            }
            if (this.a.d() == e.c.b) {
                return x.b(this.c.intValue());
            }
            throw new IllegalStateException("Unknown AesSivParameters.Variant: " + this.a.d());
        }

        public a a() throws GeneralSecurityException {
            e eVar = this.a;
            if (eVar == null || this.b == null) {
                throw new IllegalArgumentException("Cannot build without parameters and/or key material");
            }
            if (eVar.c() != this.b.c()) {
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

        public b c(Integer num) {
            this.c = num;
            return this;
        }

        public b d(cb0.b bVar) {
            this.b = bVar;
            return this;
        }

        public b e(e eVar) {
            this.a = eVar;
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

    @Override // sa0.g
    public cb0.a b() {
        return this.c;
    }

    public Integer d() {
        return this.d;
    }

    public cb0.b e() {
        return this.b;
    }

    @Override // na0.g
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public e a() {
        return this.a;
    }

    private a(e eVar, cb0.b bVar, cb0.a aVar, Integer num) {
        this.a = eVar;
        this.b = bVar;
        this.c = aVar;
        this.d = num;
    }
}
