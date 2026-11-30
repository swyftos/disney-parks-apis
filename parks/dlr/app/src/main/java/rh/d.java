package rh;

import java.security.MessageDigest;
import sh.k;
import xg.f;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class d implements f {
    private final Object b;

    public d(Object obj) {
        this.b = k.d(obj);
    }

    @Override // xg.f
    public void a(MessageDigest messageDigest) {
        messageDigest.update(this.b.toString().getBytes(f.a));
    }

    @Override // xg.f
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.b.equals(((d) obj).b);
        }
        return false;
    }

    @Override // xg.f
    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.b + '}';
    }
}
