package N4;

import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class Q5 extends M4 implements Set {
    private transient N5 b;

    Q5() {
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
        return C0522b.a(this);
    }

    public final N5 i() {
        N5 n9 = this.b;
        if (n9 != null) {
            return n9;
        }
        N5 n5J = j();
        this.b = n5J;
        return n5J;
    }

    N5 j() {
        return N5.j(toArray());
    }
}
