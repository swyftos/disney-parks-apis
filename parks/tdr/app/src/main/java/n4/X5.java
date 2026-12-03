package N4;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class X5 extends P5 {
    static final P5 f = new X5(null, new Object[0], 0);
    final transient Object[] d;
    private final transient int e;

    private X5(Object obj, Object[] objArr, int i) {
        this.d = objArr;
        this.e = i;
    }

    static X5 g(int i, Object[] objArr, O5 o9) {
        Object obj = objArr[0];
        obj.getClass();
        Object obj2 = objArr[1];
        obj2.getClass();
        C0582j3.a(obj, obj2);
        return new X5(null, objArr, 1);
    }

    @Override // N4.P5
    final M4 a() {
        return new W5(this.d, 1, this.e);
    }

    @Override // N4.P5
    final Q5 d() {
        return new U5(this, this.d, 0, this.e);
    }

    @Override // N4.P5
    final Q5 e() {
        return new V5(this, new W5(this.d, 0, this.e));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    @Override // N4.P5, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Object[] objArr = this.d;
        int i = this.e;
        if (obj != null && i == 1) {
            Object obj3 = objArr[0];
            obj3.getClass();
            if (obj3.equals(obj)) {
                obj2 = objArr[1];
                obj2.getClass();
            } else {
                obj2 = null;
            }
        } else {
            obj2 = null;
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.e;
    }
}
