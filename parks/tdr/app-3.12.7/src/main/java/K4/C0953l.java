package K4;

import java.util.Objects;

/* JADX INFO: renamed from: K4.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C0953l extends AbstractC0947f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final AbstractC0947f f4546f = new C0953l(new Object[0], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient Object[] f4547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f4548e;

    C0953l(Object[] objArr, int i10) {
        this.f4547d = objArr;
        this.f4548e = i10;
    }

    @Override // K4.AbstractC0947f, K4.AbstractC0944c
    final int a(Object[] objArr, int i10) {
        System.arraycopy(this.f4547d, 0, objArr, 0, this.f4548e);
        return this.f4548e;
    }

    @Override // K4.AbstractC0944c
    final int d() {
        return this.f4548e;
    }

    @Override // K4.AbstractC0944c
    final int g() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        Y.a(i10, this.f4548e, "index");
        Object obj = this.f4547d[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // K4.AbstractC0944c
    final Object[] h() {
        return this.f4547d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4548e;
    }
}
