package L4;

import java.util.Objects;

/* JADX INFO: renamed from: L4.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1370w0 extends AbstractC1161d0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient Object[] f6559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f6560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient int f6561f = 1;

    C1370w0(Object[] objArr, int i10, int i11) {
        this.f6559d = objArr;
        this.f6560e = i10;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C1282o.a(i10, this.f6561f, "index");
        Object obj = this.f6559d[i10 + i10 + this.f6560e];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6561f;
    }
}
