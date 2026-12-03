package M4;

import java.util.Objects;

/* JADX INFO: renamed from: M4.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0428s0 extends AbstractC0263d0 {
    static final AbstractC0263d0 f = new C0428s0(new Object[0], 0);
    final transient Object[] d;
    private final transient int e;

    C0428s0(Object[] objArr, int i) {
        this.d = objArr;
        this.e = i;
    }

    @Override // M4.AbstractC0263d0, M4.Y
    final int a(Object[] objArr, int i) {
        System.arraycopy(this.d, 0, objArr, i, this.e);
        return i + this.e;
    }

    @Override // M4.Y
    final int d() {
        return this.e;
    }

    @Override // M4.Y
    final int g() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        C0384o.a(i, this.e, "index");
        Object obj = this.d[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // M4.Y
    final Object[] i() {
        return this.d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.e;
    }
}
