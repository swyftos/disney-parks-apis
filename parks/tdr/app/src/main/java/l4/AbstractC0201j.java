package L4;

import java.util.Set;

/* JADX INFO: renamed from: L4.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC0201j extends AbstractC0194c implements Set {
    private transient AbstractC0197f b;

    AbstractC0201j() {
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

    public final AbstractC0197f i() {
        AbstractC0197f abstractC0197f = this.b;
        if (abstractC0197f != null) {
            return abstractC0197f;
        }
        AbstractC0197f abstractC0197fJ = j();
        this.b = abstractC0197fJ;
        return abstractC0197fJ;
    }

    AbstractC0197f j() {
        Object[] array = toArray();
        int i = AbstractC0197f.c;
        return AbstractC0197f.j(array, array.length);
    }
}
