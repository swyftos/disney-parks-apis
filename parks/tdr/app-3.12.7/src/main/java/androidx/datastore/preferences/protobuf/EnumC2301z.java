package androidx.datastore.preferences.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JavaType.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class EnumC2301z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC2301z f18365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC2301z f18366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC2301z f18367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC2301z f18368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC2301z f18369h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC2301z f18370i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final EnumC2301z f18371j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final EnumC2301z f18372k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final EnumC2301z f18373l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final EnumC2301z f18374m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ EnumC2301z[] f18375n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f18376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<?> f18377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f18378c;

    static {
        EnumC2301z enumC2301z = new EnumC2301z("VOID", 0, Void.class, Void.class, null);
        f18365d = enumC2301z;
        Class cls = Integer.TYPE;
        EnumC2301z enumC2301z2 = new EnumC2301z("INT", 1, cls, Integer.class, 0);
        f18366e = enumC2301z2;
        EnumC2301z enumC2301z3 = new EnumC2301z("LONG", 2, Long.TYPE, Long.class, 0L);
        f18367f = enumC2301z3;
        EnumC2301z enumC2301z4 = new EnumC2301z("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f18368g = enumC2301z4;
        EnumC2301z enumC2301z5 = new EnumC2301z("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f18369h = enumC2301z5;
        EnumC2301z enumC2301z6 = new EnumC2301z("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f18370i = enumC2301z6;
        EnumC2301z enumC2301z7 = new EnumC2301z("STRING", 6, String.class, String.class, "");
        f18371j = enumC2301z7;
        EnumC2301z enumC2301z8 = new EnumC2301z("BYTE_STRING", 7, AbstractC2283g.class, AbstractC2283g.class, AbstractC2283g.f18110b);
        f18372k = enumC2301z8;
        EnumC2301z enumC2301z9 = new EnumC2301z("ENUM", 8, cls, Integer.class, null);
        f18373l = enumC2301z9;
        EnumC2301z enumC2301z10 = new EnumC2301z("MESSAGE", 9, Object.class, Object.class, null);
        f18374m = enumC2301z10;
        f18375n = new EnumC2301z[]{enumC2301z, enumC2301z2, enumC2301z3, enumC2301z4, enumC2301z5, enumC2301z6, enumC2301z7, enumC2301z8, enumC2301z9, enumC2301z10};
    }

    private EnumC2301z(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.f18376a = cls;
        this.f18377b = cls2;
        this.f18378c = obj;
    }

    public static EnumC2301z valueOf(String str) {
        return (EnumC2301z) Enum.valueOf(EnumC2301z.class, str);
    }

    public static EnumC2301z[] values() {
        return (EnumC2301z[]) f18375n.clone();
    }

    public Class<?> a() {
        return this.f18377b;
    }
}
