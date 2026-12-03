package com.google.android.gms.internal.play_billing;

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
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class M2 {
    public static final M2 c;
    public static final M2 d;
    public static final M2 e;
    public static final M2 f;
    public static final M2 g;
    public static final M2 h;
    public static final M2 i;
    public static final M2 j;
    public static final M2 k;
    public static final M2 l;
    public static final M2 m;
    public static final M2 n;
    public static final M2 o;
    public static final M2 p;
    public static final M2 q;
    public static final M2 r;
    public static final M2 s;
    public static final M2 t;
    private static final /* synthetic */ M2[] u;
    private final N2 a;
    private final int b;

    static {
        M2 m2 = new M2("DOUBLE", 0, N2.DOUBLE, 1);
        c = m2;
        M2 m3 = new M2("FLOAT", 1, N2.FLOAT, 5);
        d = m3;
        N2 n2 = N2.LONG;
        M2 m4 = new M2("INT64", 2, n2, 0);
        e = m4;
        M2 m9 = new M2("UINT64", 3, n2, 0);
        f = m9;
        N2 n3 = N2.INT;
        M2 m10 = new M2("INT32", 4, n3, 0);
        g = m10;
        M2 m11 = new M2("FIXED64", 5, n2, 1);
        h = m11;
        M2 m12 = new M2("FIXED32", 6, n3, 5);
        i = m12;
        M2 m13 = new M2("BOOL", 7, N2.BOOLEAN, 0);
        j = m13;
        M2 m14 = new M2("STRING", 8, N2.STRING, 2);
        k = m14;
        N2 n4 = N2.MESSAGE;
        M2 m15 = new M2("GROUP", 9, n4, 3);
        l = m15;
        M2 m16 = new M2("MESSAGE", 10, n4, 2);
        m = m16;
        M2 m17 = new M2("BYTES", 11, N2.BYTE_STRING, 2);
        n = m17;
        M2 m18 = new M2("UINT32", 12, n3, 0);
        o = m18;
        M2 m19 = new M2("ENUM", 13, N2.ENUM, 0);
        p = m19;
        M2 m20 = new M2("SFIXED32", 14, n3, 5);
        q = m20;
        M2 m21 = new M2("SFIXED64", 15, n2, 1);
        r = m21;
        M2 m22 = new M2("SINT32", 16, n3, 0);
        s = m22;
        M2 m23 = new M2("SINT64", 17, n2, 0);
        t = m23;
        u = new M2[]{m2, m3, m4, m9, m10, m11, m12, m13, m14, m15, m16, m17, m18, m19, m20, m21, m22, m23};
    }

    private M2(String str, int i2, N2 n2, int i3) {
        super(str, i2);
        this.a = n2;
        this.b = i3;
    }

    public static M2[] values() {
        return (M2[]) u.clone();
    }

    public final N2 a() {
        return this.a;
    }
}
