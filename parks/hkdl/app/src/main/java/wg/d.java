package wg;

import java.security.MessageDigest;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class d implements ug.f {
    private final ug.f b;
    private final ug.f c;

    d(ug.f fVar, ug.f fVar2) {
        this.b = fVar;
        this.c = fVar2;
    }

    @Override // ug.f
    public void a(MessageDigest messageDigest) {
        this.b.a(messageDigest);
        this.c.a(messageDigest);
    }

    @Override // ug.f
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.b.equals(dVar.b) && this.c.equals(dVar.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // ug.f
    public int hashCode() {
        return (this.b.hashCode() * 31) + this.c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.b + ", signature=" + this.c + '}';
    }
}
