package io.realm;

/* JADX INFO: renamed from: io.realm.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MutableRealmInteger.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1630y implements Comparable<AbstractC1630y> {
    AbstractC1630y() {
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(AbstractC1630y abstractC1630y) {
        Long lB = b();
        Long lB2 = abstractC1630y.b();
        if (lB == null) {
            return lB2 == null ? 0 : -1;
        }
        if (lB2 == null) {
            return 1;
        }
        return lB.compareTo(lB2);
    }

    public abstract Long b();

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1630y)) {
            return false;
        }
        Long lB = b();
        Long lB2 = ((AbstractC1630y) obj).b();
        if (lB == null) {
            return lB2 == null;
        }
        return lB.equals(lB2);
    }

    public final int hashCode() {
        Long lB = b();
        if (lB == null) {
            return 0;
        }
        return lB.hashCode();
    }
}
