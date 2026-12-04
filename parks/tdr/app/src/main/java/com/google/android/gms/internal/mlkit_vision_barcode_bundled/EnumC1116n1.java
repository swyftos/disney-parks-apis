package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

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
/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class EnumC1116n1 {
    public static final EnumC1116n1 b;
    public static final EnumC1116n1 c;
    public static final EnumC1116n1 d;
    public static final EnumC1116n1 e;
    public static final EnumC1116n1 f;
    public static final EnumC1116n1 g;
    public static final EnumC1116n1 h;
    public static final EnumC1116n1 i;
    public static final EnumC1116n1 j;
    public static final EnumC1116n1 k;
    private static final /* synthetic */ EnumC1116n1[] l;
    private final Class a;

    static {
        EnumC1116n1 enumC1116n1 = new EnumC1116n1("VOID", 0, Void.class, Void.class, null);
        b = enumC1116n1;
        Class cls = Integer.TYPE;
        EnumC1116n1 enumC1116n2 = new EnumC1116n1("INT", 1, cls, Integer.class, 0);
        c = enumC1116n2;
        EnumC1116n1 enumC1116n3 = new EnumC1116n1("LONG", 2, Long.TYPE, Long.class, 0L);
        d = enumC1116n3;
        EnumC1116n1 enumC1116n4 = new EnumC1116n1("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        e = enumC1116n4;
        EnumC1116n1 enumC1116n5 = new EnumC1116n1("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f = enumC1116n5;
        EnumC1116n1 enumC1116n6 = new EnumC1116n1("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        g = enumC1116n6;
        EnumC1116n1 enumC1116n7 = new EnumC1116n1("STRING", 6, String.class, String.class, "");
        h = enumC1116n7;
        EnumC1116n1 enumC1116n8 = new EnumC1116n1("BYTE_STRING", 7, D0.class, D0.class, D0.b);
        i = enumC1116n8;
        EnumC1116n1 enumC1116n9 = new EnumC1116n1("ENUM", 8, cls, Integer.class, null);
        j = enumC1116n9;
        EnumC1116n1 enumC1116n10 = new EnumC1116n1("MESSAGE", 9, Object.class, Object.class, null);
        k = enumC1116n10;
        l = new EnumC1116n1[]{enumC1116n1, enumC1116n2, enumC1116n3, enumC1116n4, enumC1116n5, enumC1116n6, enumC1116n7, enumC1116n8, enumC1116n9, enumC1116n10};
    }

    private EnumC1116n1(String str, int i2, Class cls, Class cls2, Object obj) {
        super(str, i2);
        this.a = cls2;
    }

    public static EnumC1116n1[] values() {
        return (EnumC1116n1[]) l.clone();
    }

    public final Class a() {
        return this.a;
    }
}
