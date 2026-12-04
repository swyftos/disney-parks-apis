package Q3;

import R3.k;
import java.security.MessageDigest;
import p116x3.e;

/* JADX INFO: compiled from: ObjectKey.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f3778b;

    public d(Object obj) {
        this.f3778b = k.d(obj);
    }

    @Override // p116x3.e
    public void b(MessageDigest messageDigest) {
        messageDigest.update(this.f3778b.toString().getBytes(e.f21385a));
    }

    @Override // p116x3.e
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f3778b.equals(((d) obj).f3778b);
        }
        return false;
    }

    @Override // p116x3.e
    public int hashCode() {
        return this.f3778b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f3778b + '}';
    }
}
