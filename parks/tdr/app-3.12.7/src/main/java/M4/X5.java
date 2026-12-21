package M4;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class X5 extends P5 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final P5 f8155f = new X5(null, new Object[0], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient Object[] f8156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f8157e;

    private X5(Object obj, Object[] objArr, int i10) {
        this.f8156d = objArr;
        this.f8157e = i10;
    }

    static X5 g(int i10, Object[] objArr, O5 o10) {
        Object obj = objArr[0];
        obj.getClass();
        Object obj2 = objArr[1];
        obj2.getClass();
        C1541j3.a(obj, obj2);
        return new X5(null, objArr, 1);
    }

    @Override // M4.P5
    final M4 a() {
        return new W5(this.f8156d, 1, this.f8157e);
    }

    @Override // M4.P5
    final Q5 d() {
        return new U5(this, this.f8156d, 0, this.f8157e);
    }

    @Override // M4.P5
    final Q5 e() {
        return new V5(this, new W5(this.f8156d, 0, this.f8157e));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    @Override // M4.P5, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Object[] objArr = this.f8156d;
        int i10 = this.f8157e;
        if (obj != null && i10 == 1) {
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
        return this.f8157e;
    }
}
