package zg;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class n implements xg.f {
    private final Object b;
    private final int c;
    private final int d;
    private final Class<?> e;
    private final Class<?> f;
    private final xg.f g;
    private final Map<Class<?>, xg.l<?>> h;
    private final xg.h i;
    private int j;

    n(Object obj, xg.f fVar, int i, int i2, Map<Class<?>, xg.l<?>> map, Class<?> cls, Class<?> cls2, xg.h hVar) {
        this.b = sh.k.d(obj);
        this.g = (xg.f) sh.k.e(fVar, "Signature must not be null");
        this.c = i;
        this.d = i2;
        this.h = (Map) sh.k.d(map);
        this.e = (Class) sh.k.e(cls, "Resource class must not be null");
        this.f = (Class) sh.k.e(cls2, "Transcode class must not be null");
        this.i = (xg.h) sh.k.d(hVar);
    }

    @Override // xg.f
    public void a(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // xg.f
    public boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.b.equals(nVar.b) && this.g.equals(nVar.g) && this.d == nVar.d && this.c == nVar.c && this.h.equals(nVar.h) && this.e.equals(nVar.e) && this.f.equals(nVar.f) && this.i.equals(nVar.i)) {
                return true;
            }
        }
        return false;
    }

    @Override // xg.f
    public int hashCode() {
        if (this.j == 0) {
            int iHashCode = this.b.hashCode();
            this.j = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.g.hashCode()) * 31) + this.c) * 31) + this.d;
            this.j = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.h.hashCode();
            this.j = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.e.hashCode();
            this.j = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f.hashCode();
            this.j = iHashCode5;
            this.j = (iHashCode5 * 31) + this.i.hashCode();
        }
        return this.j;
    }

    public String toString() {
        return "EngineKey{model=" + this.b + ", width=" + this.c + ", height=" + this.d + ", resourceClass=" + this.e + ", transcodeClass=" + this.f + ", signature=" + this.g + ", hashCode=" + this.j + ", transformations=" + this.h + ", options=" + this.i + '}';
    }
}
