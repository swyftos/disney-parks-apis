package M4;

import java.util.Objects;

/* JADX INFO: renamed from: M4.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0483x0 extends AbstractC0286f0 {
    final transient Object[] d;

    private C0483x0(Object obj, Object[] objArr, int i) {
        this.d = objArr;
    }

    static C0483x0 g(int i, Object[] objArr, C0275e0 c0275e0) {
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[1];
        Objects.requireNonNull(obj2);
        H.b(obj, obj2);
        return new C0483x0(null, objArr, 1);
    }

    @Override // M4.AbstractC0286f0
    final Y a() {
        return new C0472w0(this.d, 1, 1);
    }

    @Override // M4.AbstractC0286f0
    final AbstractC0297g0 d() {
        return new C0450u0(this, this.d, 0, 1);
    }

    @Override // M4.AbstractC0286f0
    final AbstractC0297g0 e() {
        return new C0461v0(this, new C0472w0(this.d, 0, 1));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // M4.AbstractC0286f0, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            Object[] objArr = this.d;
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
