package com.google.android.gms.internal.play_billing;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class K1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final K1 f28803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final K1 f28804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final K1 f28805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final K1 f28806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final K1 f28807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final K1 f28808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final K1 f28809h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final K1 f28810i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final K1 f28811j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final K1 f28812k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ K1[] f28813l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f28814a;

    static {
        K1 k10 = new K1("VOID", 0, Void.class, Void.class, null);
        f28803b = k10;
        Class cls = Integer.TYPE;
        K1 k11 = new K1("INT", 1, cls, Integer.class, 0);
        f28804c = k11;
        K1 k12 = new K1("LONG", 2, Long.TYPE, Long.class, 0L);
        f28805d = k12;
        K1 k13 = new K1("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f28806e = k13;
        K1 k14 = new K1("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f28807f = k14;
        K1 k15 = new K1("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f28808g = k15;
        K1 k16 = new K1("STRING", 6, String.class, String.class, "");
        f28809h = k16;
        K1 k17 = new K1("BYTE_STRING", 7, AbstractC2984d1.class, AbstractC2984d1.class, AbstractC2984d1.f29088b);
        f28810i = k17;
        K1 k18 = new K1("ENUM", 8, cls, Integer.class, null);
        f28811j = k18;
        K1 k19 = new K1("MESSAGE", 9, Object.class, Object.class, null);
        f28812k = k19;
        f28813l = new K1[]{k10, k11, k12, k13, k14, k15, k16, k17, k18, k19};
    }

    private K1(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.f28814a = cls2;
    }

    public static K1[] values() {
        return (K1[]) f28813l.clone();
    }

    public final Class a() {
        return this.f28814a;
    }
}
