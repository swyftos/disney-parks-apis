package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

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
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C2 {
    public static final C2 b;
    public static final C2 c;
    public static final C2 d;
    public static final C2 e;
    public static final C2 f;
    public static final C2 g;
    public static final C2 h;
    public static final C2 i;
    public static final C2 j;
    public static final C2 k;
    public static final C2 l;
    public static final C2 m;
    public static final C2 n;
    public static final C2 o;
    public static final C2 p;
    public static final C2 q;
    public static final C2 r;
    public static final C2 s;
    private static final /* synthetic */ C2[] t;
    private final D2 a;

    static {
        C2 c2 = new C2("DOUBLE", 0, D2.DOUBLE, 1);
        b = c2;
        C2 c3 = new C2("FLOAT", 1, D2.FLOAT, 5);
        c = c3;
        D2 d2 = D2.LONG;
        C2 c4 = new C2("INT64", 2, d2, 0);
        d = c4;
        C2 c9 = new C2("UINT64", 3, d2, 0);
        e = c9;
        D2 d3 = D2.INT;
        C2 c10 = new C2("INT32", 4, d3, 0);
        f = c10;
        C2 c11 = new C2("FIXED64", 5, d2, 1);
        g = c11;
        C2 c12 = new C2("FIXED32", 6, d3, 5);
        h = c12;
        C2 c13 = new C2("BOOL", 7, D2.BOOLEAN, 0);
        i = c13;
        C2 c14 = new C2("STRING", 8, D2.STRING, 2);
        j = c14;
        D2 d4 = D2.MESSAGE;
        C2 c15 = new C2("GROUP", 9, d4, 3);
        k = c15;
        C2 c16 = new C2("MESSAGE", 10, d4, 2);
        l = c16;
        C2 c17 = new C2("BYTES", 11, D2.BYTE_STRING, 2);
        m = c17;
        C2 c18 = new C2("UINT32", 12, d3, 0);
        n = c18;
        C2 c19 = new C2("ENUM", 13, D2.ENUM, 0);
        o = c19;
        C2 c20 = new C2("SFIXED32", 14, d3, 5);
        p = c20;
        C2 c21 = new C2("SFIXED64", 15, d2, 1);
        q = c21;
        C2 c22 = new C2("SINT32", 16, d3, 0);
        r = c22;
        C2 c23 = new C2("SINT64", 17, d2, 0);
        s = c23;
        t = new C2[]{c2, c3, c4, c9, c10, c11, c12, c13, c14, c15, c16, c17, c18, c19, c20, c21, c22, c23};
    }

    private C2(String str, int i2, D2 d2, int i3) {
        super(str, i2);
        this.a = d2;
    }

    public static C2[] values() {
        return (C2[]) t.clone();
    }

    public final D2 a() {
        return this.a;
    }
}
