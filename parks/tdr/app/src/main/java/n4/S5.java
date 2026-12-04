package N4;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class S5 extends N5 {
    static final N5 e = new S5(new Object[0], 0);
    final transient Object[] c;
    private final transient int d;

    S5(Object[] objArr, int i) {
        this.c = objArr;
        this.d = i;
    }

    @Override // N4.N5, N4.M4
    final int a(Object[] objArr, int i) {
        System.arraycopy(this.c, 0, objArr, 0, this.d);
        return this.d;
    }

    @Override // N4.M4
    final int d() {
        return this.d;
    }

    @Override // N4.M4
    final int g() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        G1.a(i, this.d, "index");
        Object obj = this.c[i];
        obj.getClass();
        return obj;
    }

    @Override // N4.M4
    final Object[] h() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
