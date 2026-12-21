package com.google.android.gms.internal.measurement;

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
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class R3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final R3 f27263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final R3 f27264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final R3 f27265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final R3 f27266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final R3 f27267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final R3 f27268i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final R3 f27269j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final R3 f27270k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final R3 f27271l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final R3 f27272m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ R3[] f27273n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f27274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f27275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f27276c;

    static {
        R3 r10 = new R3("VOID", 0, Void.class, Void.class, null);
        f27263d = r10;
        Class cls = Integer.TYPE;
        R3 r11 = new R3("INT", 1, cls, Integer.class, 0);
        f27264e = r11;
        R3 r12 = new R3("LONG", 2, Long.TYPE, Long.class, 0L);
        f27265f = r12;
        R3 r13 = new R3("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f27266g = r13;
        R3 r14 = new R3("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f27267h = r14;
        R3 r15 = new R3("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f27268i = r15;
        R3 r16 = new R3("STRING", 6, String.class, String.class, "");
        f27269j = r16;
        R3 r17 = new R3("BYTE_STRING", 7, AbstractC2721j3.class, AbstractC2721j3.class, AbstractC2721j3.f27483b);
        f27270k = r17;
        R3 r18 = new R3("ENUM", 8, cls, Integer.class, null);
        f27271l = r18;
        R3 r19 = new R3("MESSAGE", 9, Object.class, Object.class, null);
        f27272m = r19;
        f27273n = new R3[]{r10, r11, r12, r13, r14, r15, r16, r17, r18, r19};
    }

    private R3(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.f27274a = cls;
        this.f27275b = cls2;
        this.f27276c = obj;
    }

    public static R3[] values() {
        return (R3[]) f27273n.clone();
    }

    public final Class a() {
        return this.f27275b;
    }
}
