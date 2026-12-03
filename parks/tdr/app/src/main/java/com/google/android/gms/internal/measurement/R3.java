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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class R3 {
    public static final R3 d;
    public static final R3 e;
    public static final R3 f;
    public static final R3 g;
    public static final R3 h;
    public static final R3 i;
    public static final R3 j;
    public static final R3 k;
    public static final R3 l;
    public static final R3 m;
    private static final /* synthetic */ R3[] n;
    private final Class a;
    private final Class b;
    private final Object c;

    static {
        R3 r3 = new R3("VOID", 0, Void.class, Void.class, null);
        d = r3;
        Class cls = Integer.TYPE;
        R3 r4 = new R3("INT", 1, cls, Integer.class, 0);
        e = r4;
        R3 r9 = new R3("LONG", 2, Long.TYPE, Long.class, 0L);
        f = r9;
        R3 r10 = new R3("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        g = r10;
        R3 r11 = new R3("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        h = r11;
        R3 r12 = new R3("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        i = r12;
        R3 r13 = new R3("STRING", 6, String.class, String.class, "");
        j = r13;
        R3 r14 = new R3("BYTE_STRING", 7, AbstractC0932j3.class, AbstractC0932j3.class, AbstractC0932j3.b);
        k = r14;
        R3 r15 = new R3("ENUM", 8, cls, Integer.class, null);
        l = r15;
        R3 r16 = new R3("MESSAGE", 9, Object.class, Object.class, null);
        m = r16;
        n = new R3[]{r3, r4, r9, r10, r11, r12, r13, r14, r15, r16};
    }

    private R3(String str, int i2, Class cls, Class cls2, Object obj) {
        super(str, i2);
        this.a = cls;
        this.b = cls2;
        this.c = obj;
    }

    public static R3[] values() {
        return (R3[]) n.clone();
    }

    public final Class a() {
        return this.b;
    }
}
