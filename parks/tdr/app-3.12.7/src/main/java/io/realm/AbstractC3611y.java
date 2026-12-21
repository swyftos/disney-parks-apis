package io.realm;

/* JADX INFO: renamed from: io.realm.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MutableRealmInteger.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC3611y implements Comparable<AbstractC3611y> {
    AbstractC3611y() {
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(AbstractC3611y abstractC3611y) {
        Long lB = b();
        Long lB2 = abstractC3611y.b();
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
        if (!(obj instanceof AbstractC3611y)) {
            return false;
        }
        Long lB = b();
        Long lB2 = ((AbstractC3611y) obj).b();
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
