package L4;

import java.util.Objects;

/* JADX INFO: renamed from: L4.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1381x0 extends AbstractC1184f0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient Object[] f6566d;

    private C1381x0(Object obj, Object[] objArr, int i10) {
        this.f6566d = objArr;
    }

    static C1381x0 g(int i10, Object[] objArr, C1173e0 c1173e0) {
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[1];
        Objects.requireNonNull(obj2);
        H.b(obj, obj2);
        return new C1381x0(null, objArr, 1);
    }

    @Override // L4.AbstractC1184f0
    final Y a() {
        return new C1370w0(this.f6566d, 1, 1);
    }

    @Override // L4.AbstractC1184f0
    final AbstractC1195g0 d() {
        return new C1348u0(this, this.f6566d, 0, 1);
    }

    @Override // L4.AbstractC1184f0
    final AbstractC1195g0 e() {
        return new C1359v0(this, new C1370w0(this.f6566d, 0, 1));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // L4.AbstractC1184f0, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            Object[] objArr = this.f6566d;
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            if (obj3.equals(obj)) {
                obj2 = objArr[1];
                Objects.requireNonNull(obj2);
            } else {
                obj2 = null;
            }
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return 1;
    }
}
