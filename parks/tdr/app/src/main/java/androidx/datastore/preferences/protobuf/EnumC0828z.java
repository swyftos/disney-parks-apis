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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class EnumC0828z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC0828z f9013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC0828z f9014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC0828z f9015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC0828z f9016g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC0828z f9017h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC0828z f9018i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final EnumC0828z f9019j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final EnumC0828z f9020k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final EnumC0828z f9021l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final EnumC0828z f9022m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ EnumC0828z[] f9023n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f9024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<?> f9025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f9026c;

    static {
        EnumC0828z enumC0828z = new EnumC0828z("VOID", 0, Void.class, Void.class, null);
        f9013d = enumC0828z;
        Class cls = Integer.TYPE;
        EnumC0828z enumC0828z2 = new EnumC0828z("INT", 1, cls, Integer.class, 0);
        f9014e = enumC0828z2;
        EnumC0828z enumC0828z3 = new EnumC0828z("LONG", 2, Long.TYPE, Long.class, 0L);
        f9015f = enumC0828z3;
        EnumC0828z enumC0828z4 = new EnumC0828z("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f9016g = enumC0828z4;
        EnumC0828z enumC0828z5 = new EnumC0828z("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f9017h = enumC0828z5;
        EnumC0828z enumC0828z6 = new EnumC0828z("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f9018i = enumC0828z6;
        EnumC0828z enumC0828z7 = new EnumC0828z("STRING", 6, String.class, String.class, "");
        f9019j = enumC0828z7;
        EnumC0828z enumC0828z8 = new EnumC0828z("BYTE_STRING", 7, AbstractC0810g.class, AbstractC0810g.class, AbstractC0810g.f8758b);
        f9020k = enumC0828z8;
        EnumC0828z enumC0828z9 = new EnumC0828z("ENUM", 8, cls, Integer.class, null);
        f9021l = enumC0828z9;
        EnumC0828z enumC0828z10 = new EnumC0828z("MESSAGE", 9, Object.class, Object.class, null);
        f9022m = enumC0828z10;
        f9023n = new EnumC0828z[]{enumC0828z, enumC0828z2, enumC0828z3, enumC0828z4, enumC0828z5, enumC0828z6, enumC0828z7, enumC0828z8, enumC0828z9, enumC0828z10};
    }

    private EnumC0828z(String str, int i5, Class cls, Class cls2, Object obj) {
        super(str, i5);
        this.f9024a = cls;
        this.f9025b = cls2;
        this.f9026c = obj;
    }

    public static EnumC0828z valueOf(String str) {
        return (EnumC0828z) Enum.valueOf(EnumC0828z.class, str);
    }

    public static EnumC0828z[] values() {
        return (EnumC0828z[]) f9023n.clone();
    }

    public Class<?> a() {
        return this.f9025b;
    }
}
