package zg;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class x implements xg.f {
    private static final sh.h<Class<?>, byte[]> j = new sh.h<>(50);
    private final ah.b b;
    private final xg.f c;
    private final xg.f d;
    private final int e;
    private final int f;
    private final Class<?> g;
    private final xg.h h;
    private final xg.l<?> i;

    x(ah.b bVar, xg.f fVar, xg.f fVar2, int i, int i2, xg.l<?> lVar, Class<?> cls, xg.h hVar) {
        this.b = bVar;
        this.c = fVar;
        this.d = fVar2;
        this.e = i;
        this.f = i2;
        this.i = lVar;
        this.g = cls;
        this.h = hVar;
    }

    private byte[] c() {
        sh.h<Class<?>, byte[]> hVar = j;
        byte[] bArrG = hVar.g(this.g);
        if (bArrG != null) {
            return bArrG;
        }
        byte[] bytes = this.g.getName().getBytes(xg.f.a);
        hVar.k(this.g, bytes);
        return bytes;
    }

    @Override // xg.f
    public void a(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.b.d(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.e).putInt(this.f).array();
        this.d.a(messageDigest);
        this.c.a(messageDigest);
        messageDigest.update(bArr);
        xg.l<?> lVar = this.i;
        if (lVar != null) {
            lVar.a(messageDigest);
        }
        this.h.a(messageDigest);
        messageDigest.update(c());
        this.b.put(bArr);
    }

    @Override // xg.f
    public boolean equals(Object obj) {
        if (obj instanceof x) {
            x xVar = (x) obj;
            if (this.f == xVar.f && this.e == xVar.e && sh.l.d(this.i, xVar.i) && this.g.equals(xVar.g) && this.c.equals(xVar.c) && this.d.equals(xVar.d) && this.h.equals(xVar.h)) {
                return true;
            }
        }
        return false;
    }

    @Override // xg.f
    public int hashCode() {
        int iHashCode = (((((this.c.hashCode() * 31) + this.d.hashCode()) * 31) + this.e) * 31) + this.f;
        xg.l<?> lVar = this.i;
        if (lVar != null) {
            iHashCode = (iHashCode * 31) + lVar.hashCode();
        }
        return (((iHashCode * 31) + this.g.hashCode()) * 31) + this.h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.c + ", signature=" + this.d + ", width=" + this.e + ", height=" + this.f + ", decodedResourceClass=" + this.g + ", transformation='" + this.i + "', options=" + this.h + '}';
    }
}
