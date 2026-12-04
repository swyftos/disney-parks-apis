package com.google.android.gms.internal.measurement;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'd' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class EnumC0910g5 {
    public static final EnumC0910g5 b;
    public static final EnumC0910g5 c;
    public static final EnumC0910g5 d;
    public static final EnumC0910g5 e;
    public static final EnumC0910g5 f;
    public static final EnumC0910g5 g;
    public static final EnumC0910g5 h;
    public static final EnumC0910g5 i;
    public static final EnumC0910g5 j;
    public static final EnumC0910g5 k;
    public static final EnumC0910g5 l;
    public static final EnumC0910g5 m;
    public static final EnumC0910g5 n;
    public static final EnumC0910g5 o;
    public static final EnumC0910g5 p;
    public static final EnumC0910g5 q;
    public static final EnumC0910g5 r;
    public static final EnumC0910g5 s;
    private static final /* synthetic */ EnumC0910g5[] t;
    private final EnumC0918h5 a;

    static {
        EnumC0910g5 enumC0910g5 = new EnumC0910g5("DOUBLE", 0, EnumC0918h5.DOUBLE, 1);
        b = enumC0910g5;
        EnumC0910g5 enumC0910g6 = new EnumC0910g5("FLOAT", 1, EnumC0918h5.FLOAT, 5);
        c = enumC0910g6;
        EnumC0918h5 enumC0918h5 = EnumC0918h5.LONG;
        EnumC0910g5 enumC0910g7 = new EnumC0910g5("INT64", 2, enumC0918h5, 0);
        d = enumC0910g7;
        EnumC0910g5 enumC0910g8 = new EnumC0910g5("UINT64", 3, enumC0918h5, 0);
        e = enumC0910g8;
        EnumC0918h5 enumC0918h6 = EnumC0918h5.INT;
        EnumC0910g5 enumC0910g9 = new EnumC0910g5("INT32", 4, enumC0918h6, 0);
        f = enumC0910g9;
        EnumC0910g5 enumC0910g10 = new EnumC0910g5("FIXED64", 5, enumC0918h5, 1);
        g = enumC0910g10;
        EnumC0910g5 enumC0910g11 = new EnumC0910g5("FIXED32", 6, enumC0918h6, 5);
        h = enumC0910g11;
        EnumC0910g5 enumC0910g12 = new EnumC0910g5("BOOL", 7, EnumC0918h5.BOOLEAN, 0);
        i = enumC0910g12;
        EnumC0910g5 enumC0910g13 = new EnumC0910g5("STRING", 8, EnumC0918h5.STRING, 2);
        j = enumC0910g13;
        EnumC0918h5 enumC0918h7 = EnumC0918h5.MESSAGE;
        EnumC0910g5 enumC0910g14 = new EnumC0910g5("GROUP", 9, enumC0918h7, 3);
        k = enumC0910g14;
        EnumC0910g5 enumC0910g15 = new EnumC0910g5("MESSAGE", 10, enumC0918h7, 2);
        l = enumC0910g15;
        EnumC0910g5 enumC0910g16 = new EnumC0910g5("BYTES", 11, EnumC0918h5.BYTE_STRING, 2);
        m = enumC0910g16;
        EnumC0910g5 enumC0910g17 = new EnumC0910g5("UINT32", 12, enumC0918h6, 0);
        n = enumC0910g17;
        EnumC0910g5 enumC0910g18 = new EnumC0910g5("ENUM", 13, EnumC0918h5.ENUM, 0);
        o = enumC0910g18;
        EnumC0910g5 enumC0910g19 = new EnumC0910g5("SFIXED32", 14, enumC0918h6, 5);
        p = enumC0910g19;
        EnumC0910g5 enumC0910g20 = new EnumC0910g5("SFIXED64", 15, enumC0918h5, 1);
        q = enumC0910g20;
        EnumC0910g5 enumC0910g21 = new EnumC0910g5("SINT32", 16, enumC0918h6, 0);
        r = enumC0910g21;
        EnumC0910g5 enumC0910g22 = new EnumC0910g5("SINT64", 17, enumC0918h5, 0);
        s = enumC0910g22;
        t = new EnumC0910g5[]{enumC0910g5, enumC0910g6, enumC0910g7, enumC0910g8, enumC0910g9, enumC0910g10, enumC0910g11, enumC0910g12, enumC0910g13, enumC0910g14, enumC0910g15, enumC0910g16, enumC0910g17, enumC0910g18, enumC0910g19, enumC0910g20, enumC0910g21, enumC0910g22};
    }

    private EnumC0910g5(String str, int i2, EnumC0918h5 enumC0918h5, int i3) {
        super(str, i2);
        this.a = enumC0918h5;
    }

    public static EnumC0910g5[] values() {
        return (EnumC0910g5[]) t.clone();
    }

    public final EnumC0918h5 a() {
        return this.a;
    }
}
