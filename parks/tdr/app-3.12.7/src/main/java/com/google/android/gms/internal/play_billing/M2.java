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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class M2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final M2 f28825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final M2 f28826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final M2 f28827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final M2 f28828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final M2 f28829g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final M2 f28830h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final M2 f28831i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final M2 f28832j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final M2 f28833k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final M2 f28834l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final M2 f28835m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final M2 f28836n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final M2 f28837o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final M2 f28838p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final M2 f28839q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final M2 f28840r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final M2 f28841s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final M2 f28842t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ M2[] f28843u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N2 f28844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f28845b;

    static {
        M2 m10 = new M2("DOUBLE", 0, N2.DOUBLE, 1);
        f28825c = m10;
        M2 m11 = new M2("FLOAT", 1, N2.FLOAT, 5);
        f28826d = m11;
        N2 n10 = N2.LONG;
        M2 m12 = new M2("INT64", 2, n10, 0);
        f28827e = m12;
        M2 m13 = new M2("UINT64", 3, n10, 0);
        f28828f = m13;
        N2 n11 = N2.INT;
        M2 m14 = new M2("INT32", 4, n11, 0);
        f28829g = m14;
        M2 m15 = new M2("FIXED64", 5, n10, 1);
        f28830h = m15;
        M2 m16 = new M2("FIXED32", 6, n11, 5);
        f28831i = m16;
        M2 m17 = new M2("BOOL", 7, N2.BOOLEAN, 0);
        f28832j = m17;
        M2 m18 = new M2("STRING", 8, N2.STRING, 2);
        f28833k = m18;
        N2 n12 = N2.MESSAGE;
        M2 m19 = new M2("GROUP", 9, n12, 3);
        f28834l = m19;
        M2 m20 = new M2("MESSAGE", 10, n12, 2);
        f28835m = m20;
        M2 m21 = new M2("BYTES", 11, N2.BYTE_STRING, 2);
        f28836n = m21;
        M2 m22 = new M2("UINT32", 12, n11, 0);
        f28837o = m22;
        M2 m23 = new M2("ENUM", 13, N2.ENUM, 0);
        f28838p = m23;
        M2 m24 = new M2("SFIXED32", 14, n11, 5);
        f28839q = m24;
        M2 m25 = new M2("SFIXED64", 15, n10, 1);
        f28840r = m25;
        M2 m26 = new M2("SINT32", 16, n11, 0);
        f28841s = m26;
        M2 m27 = new M2("SINT64", 17, n10, 0);
        f28842t = m27;
        f28843u = new M2[]{m10, m11, m12, m13, m14, m15, m16, m17, m18, m19, m20, m21, m22, m23, m24, m25, m26, m27};
    }

    private M2(String str, int i10, N2 n10, int i11) {
        super(str, i10);
        this.f28844a = n10;
        this.f28845b = i11;
    }

    public static M2[] values() {
        return (M2[]) f28843u.clone();
    }

    public final N2 a() {
        return this.f28844a;
    }
}
