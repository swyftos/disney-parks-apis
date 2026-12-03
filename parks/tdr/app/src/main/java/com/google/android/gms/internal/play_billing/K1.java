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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class K1 {
    public static final K1 b;
    public static final K1 c;
    public static final K1 d;
    public static final K1 e;
    public static final K1 f;
    public static final K1 g;
    public static final K1 h;
    public static final K1 i;
    public static final K1 j;
    public static final K1 k;
    private static final /* synthetic */ K1[] l;
    private final Class a;

    static {
        K1 k1 = new K1("VOID", 0, Void.class, Void.class, null);
        b = k1;
        Class cls = Integer.TYPE;
        K1 k2 = new K1("INT", 1, cls, Integer.class, 0);
        c = k2;
        K1 k3 = new K1("LONG", 2, Long.TYPE, Long.class, 0L);
        d = k3;
        K1 k4 = new K1("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        e = k4;
        K1 k9 = new K1("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f = k9;
        K1 k10 = new K1("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        g = k10;
        K1 k11 = new K1("STRING", 6, String.class, String.class, "");
        h = k11;
        K1 k12 = new K1("BYTE_STRING", 7, AbstractC1195d1.class, AbstractC1195d1.class, AbstractC1195d1.b);
        i = k12;
        K1 k13 = new K1("ENUM", 8, cls, Integer.class, null);
        j = k13;
        K1 k14 = new K1("MESSAGE", 9, Object.class, Object.class, null);
        k = k14;
        l = new K1[]{k1, k2, k3, k4, k9, k10, k11, k12, k13, k14};
    }

    private K1(String str, int i2, Class cls, Class cls2, Object obj) {
        super(str, i2);
        this.a = cls2;
    }

    public static K1[] values() {
        return (K1[]) l.clone();
    }

    public final Class a() {
        return this.a;
    }
}
