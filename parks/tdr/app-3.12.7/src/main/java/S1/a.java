package S1;

/* JADX INFO: compiled from: SimpleSQLiteQuery.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f11042b;

    public a(String str, Object[] objArr) {
        this.f11041a = str;
        this.f11042b = objArr;
    }

    private static void b(d dVar, int i10, Object obj) {
        if (obj == null) {
            dVar.O0(i10);
            return;
        }
        if (obj instanceof byte[]) {
            dVar.x0(i10, (byte[]) obj);
            return;
        }
        if (obj instanceof Float) {
            dVar.y(i10, ((Float) obj).floatValue());
            return;
        }
        if (obj instanceof Double) {
            dVar.y(i10, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Long) {
            dVar.w0(i10, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof Integer) {
            dVar.w0(i10, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Short) {
            dVar.w0(i10, ((Short) obj).shortValue());
            return;
        }
        if (obj instanceof Byte) {
            dVar.w0(i10, ((Byte) obj).byteValue());
            return;
        }
        if (obj instanceof String) {
            dVar.n0(i10, (String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            dVar.w0(i10, ((Boolean) obj).booleanValue() ? 1L : 0L);
            return;
        }
        throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i10 + " Supported types: null, byte[], float, double, long, int, short, byte, string");
    }

    public static void d(d dVar, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i10 = 0;
        while (i10 < length) {
            Object obj = objArr[i10];
            i10++;
            b(dVar, i10, obj);
        }
    }

    @Override // S1.e
    public void a(d dVar) {
        d(dVar, this.f11042b);
    }

    @Override // S1.e
    public String c() {
        return this.f11041a;
    }

    public a(String str) {
        this(str, null);
    }
}
