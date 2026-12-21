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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C2 f27747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2 f27748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2 f27749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C2 f27750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C2 f27751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C2 f27752g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C2 f27753h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C2 f27754i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C2 f27755j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C2 f27756k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C2 f27757l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C2 f27758m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C2 f27759n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C2 f27760o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C2 f27761p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C2 f27762q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C2 f27763r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final C2 f27764s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final /* synthetic */ C2[] f27765t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D2 f27766a;

    static {
        C2 c10 = new C2("DOUBLE", 0, D2.DOUBLE, 1);
        f27747b = c10;
        C2 c11 = new C2("FLOAT", 1, D2.FLOAT, 5);
        f27748c = c11;
        D2 d10 = D2.LONG;
        C2 c12 = new C2("INT64", 2, d10, 0);
        f27749d = c12;
        C2 c13 = new C2("UINT64", 3, d10, 0);
        f27750e = c13;
        D2 d11 = D2.INT;
        C2 c14 = new C2("INT32", 4, d11, 0);
        f27751f = c14;
        C2 c15 = new C2("FIXED64", 5, d10, 1);
        f27752g = c15;
        C2 c16 = new C2("FIXED32", 6, d11, 5);
        f27753h = c16;
        C2 c17 = new C2("BOOL", 7, D2.BOOLEAN, 0);
        f27754i = c17;
        C2 c18 = new C2("STRING", 8, D2.STRING, 2);
        f27755j = c18;
        D2 d12 = D2.MESSAGE;
        C2 c19 = new C2("GROUP", 9, d12, 3);
        f27756k = c19;
        C2 c20 = new C2("MESSAGE", 10, d12, 2);
        f27757l = c20;
        C2 c21 = new C2("BYTES", 11, D2.BYTE_STRING, 2);
        f27758m = c21;
        C2 c22 = new C2("UINT32", 12, d11, 0);
        f27759n = c22;
        C2 c23 = new C2("ENUM", 13, D2.ENUM, 0);
        f27760o = c23;
        C2 c24 = new C2("SFIXED32", 14, d11, 5);
        f27761p = c24;
        C2 c25 = new C2("SFIXED64", 15, d10, 1);
        f27762q = c25;
        C2 c26 = new C2("SINT32", 16, d11, 0);
        f27763r = c26;
        C2 c27 = new C2("SINT64", 17, d10, 0);
        f27764s = c27;
        f27765t = new C2[]{c10, c11, c12, c13, c14, c15, c16, c17, c18, c19, c20, c21, c22, c23, c24, c25, c26, c27};
    }

    private C2(String str, int i10, D2 d10, int i11) {
        super(str, i10);
        this.f27766a = d10;
    }

    public static C2[] values() {
        return (C2[]) f27765t.clone();
    }

    public final D2 a() {
        return this.f27766a;
    }
}
