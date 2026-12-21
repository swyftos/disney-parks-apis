package L4;

import java.util.Objects;

/* JADX INFO: renamed from: L4.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1326s0 extends AbstractC1161d0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final AbstractC1161d0 f6474f = new C1326s0(new Object[0], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient Object[] f6475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f6476e;

    C1326s0(Object[] objArr, int i10) {
        this.f6475d = objArr;
        this.f6476e = i10;
    }

    @Override // L4.AbstractC1161d0, L4.Y
    final int a(Object[] objArr, int i10) {
        System.arraycopy(this.f6475d, 0, objArr, i10, this.f6476e);
        return i10 + this.f6476e;
    }

    @Override // L4.Y
    final int d() {
        return this.f6476e;
    }

    @Override // L4.Y
    final int g() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C1282o.a(i10, this.f6476e, "index");
        Object obj = this.f6475d[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // L4.Y
    final Object[] i() {
        return this.f6475d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6476e;
    }
}
