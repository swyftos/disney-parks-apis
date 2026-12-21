package L4;

import java.util.List;

/* JADX INFO: renamed from: L4.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1149c0 extends AbstractC1161d0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient int f6223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final transient int f6224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ AbstractC1161d0 f6225f;

    C1149c0(AbstractC1161d0 abstractC1161d0, int i10, int i11) {
        this.f6225f = abstractC1161d0;
        this.f6223d = i10;
        this.f6224e = i11;
    }

    @Override // L4.Y
    final int d() {
        return this.f6225f.g() + this.f6223d + this.f6224e;
    }

    @Override // L4.Y
    final int g() {
        return this.f6225f.g() + this.f6223d;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C1282o.a(i10, this.f6224e, "index");
        return this.f6225f.get(i10 + this.f6223d);
    }

    @Override // L4.Y
    final Object[] i() {
        return this.f6225f.i();
    }

    @Override // L4.AbstractC1161d0
    /* JADX INFO: renamed from: j */
    public final AbstractC1161d0 subList(int i10, int i11) {
        C1282o.d(i10, i11, this.f6224e);
        int i12 = this.f6223d;
        return this.f6225f.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6224e;
    }

    @Override // L4.AbstractC1161d0, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
