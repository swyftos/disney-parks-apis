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
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class B3 {
    public static final B3 A;
    public static final B3 B;
    public static final B3 C;
    public static final B3 D;
    public static final B3 E;
    public static final B3 F;
    public static final B3 G;
    public static final B3 H;
    public static final B3 I;
    public static final B3 J;
    public static final B3 V;
    public static final B3 W;
    public static final B3 X;
    public static final B3 Y;
    public static final B3 Z;
    public static final B3 d;
    public static final B3 e;
    public static final B3 f;
    public static final B3 g;
    public static final B3 h;
    public static final B3 i;
    public static final B3 i0;
    public static final B3 j;
    public static final B3 j0;
    public static final B3 k;
    public static final B3 k0;
    public static final B3 l;
    public static final B3 l0;
    public static final B3 m;
    public static final B3 m0;
    public static final B3 n;
    public static final B3 n0;
    public static final B3 o;
    public static final B3 o0;
    public static final B3 p;
    public static final B3 p0;
    public static final B3 q;
    public static final B3 q0;
    public static final B3 r;
    public static final B3 r0;
    public static final B3 s;
    public static final B3 s0;
    public static final B3 t;
    public static final B3 t0;
    public static final B3 u;
    public static final B3 u0;
    public static final B3 v;
    private static final B3[] v0;
    public static final B3 w;
    private static final /* synthetic */ B3[] w0;
    public static final B3 x;
    public static final B3 y;
    public static final B3 z;
    private final R3 a;
    private final int b;
    private final Class c;

    static {
        R3 r3 = R3.h;
        B3 b3 = new B3("DOUBLE", 0, 0, 1, r3);
        d = b3;
        R3 r4 = R3.g;
        B3 b4 = new B3("FLOAT", 1, 1, 1, r4);
        e = b4;
        R3 r9 = R3.f;
        B3 b9 = new B3("INT64", 2, 2, 1, r9);
        f = b9;
        B3 b10 = new B3("UINT64", 3, 3, 1, r9);
        g = b10;
        R3 r10 = R3.e;
        B3 b11 = new B3("INT32", 4, 4, 1, r10);
        h = b11;
        B3 b12 = new B3("FIXED64", 5, 5, 1, r9);
        i = b12;
        B3 b13 = new B3("FIXED32", 6, 6, 1, r10);
        j = b13;
        R3 r11 = R3.i;
        B3 b14 = new B3("BOOL", 7, 7, 1, r11);
        k = b14;
        R3 r12 = R3.j;
        B3 b15 = new B3("STRING", 8, 8, 1, r12);
        l = b15;
        R3 r13 = R3.m;
        B3 b16 = new B3("MESSAGE", 9, 9, 1, r13);
        m = b16;
        R3 r14 = R3.k;
        B3 b17 = new B3("BYTES", 10, 10, 1, r14);
        n = b17;
        B3 b18 = new B3("UINT32", 11, 11, 1, r10);
        o = b18;
        R3 r15 = R3.l;
        B3 b19 = new B3("ENUM", 12, 12, 1, r15);
        p = b19;
        B3 b20 = new B3("SFIXED32", 13, 13, 1, r10);
        q = b20;
        B3 b21 = new B3("SFIXED64", 14, 14, 1, r9);
        r = b21;
        B3 b22 = new B3("SINT32", 15, 15, 1, r10);
        s = b22;
        B3 b23 = new B3("SINT64", 16, 16, 1, r9);
        t = b23;
        B3 b24 = new B3("GROUP", 17, 17, 1, r13);
        u = b24;
        B3 b25 = new B3("DOUBLE_LIST", 18, 18, 2, r3);
        v = b25;
        B3 b26 = new B3("FLOAT_LIST", 19, 19, 2, r4);
        w = b26;
        B3 b27 = new B3("INT64_LIST", 20, 20, 2, r9);
        x = b27;
        B3 b28 = new B3("UINT64_LIST", 21, 21, 2, r9);
        y = b28;
        B3 b29 = new B3("INT32_LIST", 22, 22, 2, r10);
        z = b29;
        B3 b30 = new B3("FIXED64_LIST", 23, 23, 2, r9);
        A = b30;
        B3 b31 = new B3("FIXED32_LIST", 24, 24, 2, r10);
        B = b31;
        B3 b32 = new B3("BOOL_LIST", 25, 25, 2, r11);
        C = b32;
        B3 b33 = new B3("STRING_LIST", 26, 26, 2, r12);
        D = b33;
        B3 b34 = new B3("MESSAGE_LIST", 27, 27, 2, r13);
        E = b34;
        B3 b35 = new B3("BYTES_LIST", 28, 28, 2, r14);
        F = b35;
        B3 b36 = new B3("UINT32_LIST", 29, 29, 2, r10);
        G = b36;
        B3 b37 = new B3("ENUM_LIST", 30, 30, 2, r15);
        H = b37;
        B3 b38 = new B3("SFIXED32_LIST", 31, 31, 2, r10);
        I = b38;
        B3 b39 = new B3("SFIXED64_LIST", 32, 32, 2, r9);
        J = b39;
        B3 b40 = new B3("SINT32_LIST", 33, 33, 2, r10);
        V = b40;
        B3 b41 = new B3("SINT64_LIST", 34, 34, 2, r9);
        W = b41;
        B3 b42 = new B3("DOUBLE_LIST_PACKED", 35, 35, 3, r3);
        X = b42;
        B3 b43 = new B3("FLOAT_LIST_PACKED", 36, 36, 3, r4);
        Y = b43;
        B3 b44 = new B3("INT64_LIST_PACKED", 37, 37, 3, r9);
        Z = b44;
        B3 b45 = new B3("UINT64_LIST_PACKED", 38, 38, 3, r9);
        i0 = b45;
        B3 b46 = new B3("INT32_LIST_PACKED", 39, 39, 3, r10);
        j0 = b46;
        B3 b47 = new B3("FIXED64_LIST_PACKED", 40, 40, 3, r9);
        k0 = b47;
        B3 b48 = new B3("FIXED32_LIST_PACKED", 41, 41, 3, r10);
        l0 = b48;
        B3 b49 = new B3("BOOL_LIST_PACKED", 42, 42, 3, r11);
        m0 = b49;
        B3 b50 = new B3("UINT32_LIST_PACKED", 43, 43, 3, r10);
        n0 = b50;
        B3 b51 = new B3("ENUM_LIST_PACKED", 44, 44, 3, r15);
        o0 = b51;
        B3 b52 = new B3("SFIXED32_LIST_PACKED", 45, 45, 3, r10);
        p0 = b52;
        B3 b53 = new B3("SFIXED64_LIST_PACKED", 46, 46, 3, r9);
        q0 = b53;
        B3 b54 = new B3("SINT32_LIST_PACKED", 47, 47, 3, r10);
        r0 = b54;
        B3 b55 = new B3("SINT64_LIST_PACKED", 48, 48, 3, r9);
        s0 = b55;
        B3 b56 = new B3("GROUP_LIST", 49, 49, 2, r13);
        t0 = b56;
        B3 b57 = new B3("MAP", 50, 50, 4, R3.d);
        u0 = b57;
        w0 = new B3[]{b3, b4, b9, b10, b11, b12, b13, b14, b15, b16, b17, b18, b19, b20, b21, b22, b23, b24, b25, b26, b27, b28, b29, b30, b31, b32, b33, b34, b35, b36, b37, b38, b39, b40, b41, b42, b43, b44, b45, b46, b47, b48, b49, b50, b51, b52, b53, b54, b55, b56, b57};
        B3[] b3ArrValues = values();
        v0 = new B3[b3ArrValues.length];
        for (B3 b58 : b3ArrValues) {
            v0[b58.b] = b58;
        }
    }

    private B3(String str, int i2, int i3, int i4, R3 r3) {
        super(str, i2);
        this.b = i3;
        this.a = r3;
        R3 r4 = R3.d;
        int i9 = i4 - 1;
        if (i9 == 1 || i9 == 3) {
            this.c = r3.a();
        } else {
            this.c = null;
        }
        if (i4 == 1) {
            r3.ordinal();
        }
    }

    public static B3[] values() {
        return (B3[]) w0.clone();
    }

    public final int zza() {
        return this.b;
    }
}
