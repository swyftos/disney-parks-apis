package oh;

import java.security.MessageDigest;
import ph.k;
import ug.f;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d implements f {
    private final Object b;

    public d(Object obj) {
        this.b = k.e(obj);
    }

    @Override // ug.f
    public void a(MessageDigest messageDigest) {
        messageDigest.update(this.b.toString().getBytes(f.a));
    }

    @Override // ug.f
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.b.equals(((d) obj).b);
        }
        return false;
    }

    @Override // ug.f
    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.b + '}';
    }
}
