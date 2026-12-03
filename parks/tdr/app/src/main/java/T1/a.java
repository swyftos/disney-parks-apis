package T1;

/* JADX INFO: compiled from: SimpleSQLiteQuery.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f4287b;

    public a(String str, Object[] objArr) {
        this.f4286a = str;
        this.f4287b = objArr;
    }

    private static void b(d dVar, int i5, Object obj) {
        if (obj == null) {
            dVar.O0(i5);
            return;
        }
        if (obj instanceof byte[]) {
            dVar.v0(i5, (byte[]) obj);
            return;
        }
        if (obj instanceof Float) {
            dVar.w(i5, ((Float) obj).floatValue());
            return;
        }
        if (obj instanceof Double) {
            dVar.w(i5, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Long) {
            dVar.u0(i5, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof Integer) {
            dVar.u0(i5, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Short) {
            dVar.u0(i5, ((Short) obj).shortValue());
            return;
        }
        if (obj instanceof Byte) {
            dVar.u0(i5, ((Byte) obj).byteValue());
            return;
        }
        if (obj instanceof String) {
            dVar.k0(i5, (String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            dVar.u0(i5, ((Boolean) obj).booleanValue() ? 1L : 0L);
            return;
        }
        throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i5 + " Supported types: null, byte[], float, double, long, int, short, byte, string");
    }

    public static void d(d dVar, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i5 = 0;
        while (i5 < length) {
            Object obj = objArr[i5];
            i5++;
            b(dVar, i5, obj);
        }
    }

    @Override // T1.e
    public void a(d dVar) {
        d(dVar, this.f4287b);
    }

    @Override // T1.e
    public String c() {
        return this.f4286a;
    }

    public a(String str) {
        this(str, null);
    }
}
