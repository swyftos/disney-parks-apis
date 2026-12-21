package M4;

import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class Q5 extends M4 implements Set {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient N5 f8069b;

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
        return C1481b.a(this);
    }

    public final N5 i() {
        N5 n10 = this.f8069b;
        if (n10 != null) {
            return n10;
        }
        N5 n5J = j();
        this.f8069b = n5J;
        return n5J;
    }

    N5 j() {
        return N5.j(toArray());
    }
}
