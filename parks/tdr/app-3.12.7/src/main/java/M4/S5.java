package M4;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class S5 extends N5 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final N5 f8087e = new S5(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Object[] f8088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f8089d;

    S5(Object[] objArr, int i10) {
        this.f8088c = objArr;
        this.f8089d = i10;
    }

    @Override // M4.N5, M4.M4
    final int a(Object[] objArr, int i10) {
        System.arraycopy(this.f8088c, 0, objArr, 0, this.f8089d);
        return this.f8089d;
    }

    @Override // M4.M4
    final int d() {
        return this.f8089d;
    }

    @Override // M4.M4
    final int g() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        G1.a(i10, this.f8089d, "index");
        Object obj = this.f8088c[i10];
        obj.getClass();
        return obj;
    }

    @Override // M4.M4
    final Object[] h() {
        return this.f8088c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8089d;
    }
}
