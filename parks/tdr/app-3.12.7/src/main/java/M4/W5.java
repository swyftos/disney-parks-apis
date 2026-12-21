package M4;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class W5 extends N5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient Object[] f8141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f8142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f8143e;

    W5(Object[] objArr, int i10, int i11) {
        this.f8141c = objArr;
        this.f8142d = i10;
        this.f8143e = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        G1.a(i10, this.f8143e, "index");
        Object obj = this.f8141c[i10 + i10 + this.f8142d];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8143e;
    }
}
