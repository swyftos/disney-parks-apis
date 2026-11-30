package zg;

import java.security.MessageDigest;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class d implements xg.f {
    private final xg.f b;
    private final xg.f c;

    d(xg.f fVar, xg.f fVar2) {
        this.b = fVar;
        this.c = fVar2;
    }

    @Override // xg.f
    public void a(MessageDigest messageDigest) {
        this.b.a(messageDigest);
        this.c.a(messageDigest);
    }

    @Override // xg.f
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.b.equals(dVar.b) && this.c.equals(dVar.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // xg.f
    public int hashCode() {
        return (this.b.hashCode() * 31) + this.c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.b + ", signature=" + this.c + '}';
    }
}
