package K4;

import java.util.Set;

/* JADX INFO: renamed from: K4.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC0951j extends AbstractC0944c implements Set {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient AbstractC0947f f4545b;

    AbstractC0951j() {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return r.a(this);
    }

    public final AbstractC0947f i() {
        AbstractC0947f abstractC0947f = this.f4545b;
        if (abstractC0947f != null) {
            return abstractC0947f;
        }
        AbstractC0947f abstractC0947fJ = j();
        this.f4545b = abstractC0947fJ;
        return abstractC0947fJ;
    }

    AbstractC0947f j() {
        Object[] array = toArray();
        int i10 = AbstractC0947f.f4535c;
        return AbstractC0947f.j(array, array.length);
    }
}
