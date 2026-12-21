package K4;

import java.util.Objects;

/* JADX INFO: renamed from: K4.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C0957p extends AbstractC0947f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient Object[] f4555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f4556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient int f4557f;

    C0957p(Object[] objArr, int i10, int i11) {
        this.f4555d = objArr;
        this.f4556e = i10;
        this.f4557f = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        Y.a(i10, this.f4557f, "index");
        Object obj = this.f4555d[i10 + i10 + this.f4556e];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4557f;
    }
}
