package L4;

import java.util.Set;

/* JADX INFO: renamed from: L4.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC1195g0 extends Y implements Set {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient AbstractC1161d0 f6305b;

    AbstractC1195g0() {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return C1403z0.b(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return C1403z0.a(this);
    }

    public final AbstractC1161d0 j() {
        AbstractC1161d0 abstractC1161d0 = this.f6305b;
        if (abstractC1161d0 != null) {
            return abstractC1161d0;
        }
        AbstractC1161d0 abstractC1161d0K = k();
        this.f6305b = abstractC1161d0K;
        return abstractC1161d0K;
    }

    AbstractC1161d0 k() {
        Object[] array = toArray();
        int i10 = AbstractC1161d0.f6238c;
        return AbstractC1161d0.k(array, array.length);
    }
}
