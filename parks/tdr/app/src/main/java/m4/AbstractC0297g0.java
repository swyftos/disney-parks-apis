package M4;

import java.util.Set;

/* JADX INFO: renamed from: M4.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC0297g0 extends Y implements Set {
    private transient AbstractC0263d0 b;

    AbstractC0297g0() {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return C0505z0.b(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return C0505z0.a(this);
    }

    public final AbstractC0263d0 j() {
        AbstractC0263d0 abstractC0263d0 = this.b;
        if (abstractC0263d0 != null) {
            return abstractC0263d0;
        }
        AbstractC0263d0 abstractC0263d0K = k();
        this.b = abstractC0263d0K;
        return abstractC0263d0K;
    }

    AbstractC0263d0 k() {
        Object[] array = toArray();
        int i = AbstractC0263d0.c;
        return AbstractC0263d0.k(array, array.length);
    }
}
