package com.google.android.gms.internal.gtm;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzbfr' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class zzug {
    public static final zzug zzbfp;
    public static final zzug zzbfq;
    public static final zzug zzbfr;
    public static final zzug zzbfs;
    public static final zzug zzbft;
    public static final zzug zzbfu;
    public static final zzug zzbfv;
    public static final zzug zzbfw;
    public static final zzug zzbfx;
    public static final zzug zzbfy;
    public static final zzug zzbfz;
    public static final zzug zzbga;
    public static final zzug zzbgb;
    public static final zzug zzbgc;
    public static final zzug zzbgd;
    public static final zzug zzbge;
    public static final zzug zzbgf;
    public static final zzug zzbgg;
    private static final /* synthetic */ zzug[] zzbgj;
    private final zzul zzbgh;
    private final int zzbgi;

    public static zzug[] values() {
        return (zzug[]) zzbgj.clone();
    }

    private zzug(String str, int i, zzul zzulVar, int i2) {
        super(str, i);
        this.zzbgh = zzulVar;
        this.zzbgi = i2;
    }

    public final zzul zzrs() {
        return this.zzbgh;
    }

    public final int zzrt() {
        return this.zzbgi;
    }

    /* synthetic */ zzug(String str, int i, zzul zzulVar, int i2, zzuf zzufVar) {
        this(str, i, zzulVar, i2);
    }

    static {
        zzug zzugVar = new zzug("DOUBLE", 0, zzul.DOUBLE, 1);
        zzbfp = zzugVar;
        zzug zzugVar2 = new zzug("FLOAT", 1, zzul.FLOAT, 5);
        zzbfq = zzugVar2;
        zzul zzulVar = zzul.LONG;
        final int i = 2;
        zzug zzugVar3 = new zzug("INT64", 2, zzulVar, 0);
        zzbfr = zzugVar3;
        final int i2 = 3;
        zzug zzugVar4 = new zzug("UINT64", 3, zzulVar, 0);
        zzbfs = zzugVar4;
        zzul zzulVar2 = zzul.INT;
        zzug zzugVar5 = new zzug("INT32", 4, zzulVar2, 0);
        zzbft = zzugVar5;
        zzug zzugVar6 = new zzug("FIXED64", 5, zzulVar, 1);
        zzbfu = zzugVar6;
        zzug zzugVar7 = new zzug("FIXED32", 6, zzulVar2, 5);
        zzbfv = zzugVar7;
        zzug zzugVar8 = new zzug("BOOL", 7, zzul.BOOLEAN, 0);
        zzbfw = zzugVar8;
        final zzul zzulVar3 = zzul.STRING;
        final String str = "STRING";
        final int i3 = 8;
        zzug zzugVar9 = new zzug(str, i3, zzulVar3, i) { // from class: com.google.android.gms.internal.gtm.zzuh
            {
                int i4 = 2;
                zzuf zzufVar = null;
                int i5 = 8;
            }
        };
        zzbfx = zzugVar9;
        final zzul zzulVar4 = zzul.MESSAGE;
        final String str2 = "GROUP";
        final int i4 = 9;
        zzug zzugVar10 = new zzug(str2, i4, zzulVar4, i2) { // from class: com.google.android.gms.internal.gtm.zzui
            {
                int i5 = 3;
                zzuf zzufVar = null;
                int i6 = 9;
            }
        };
        zzbfy = zzugVar10;
        final String str3 = "MESSAGE";
        final int i5 = 10;
        final int i6 = 2;
        zzug zzugVar11 = new zzug(str3, i5, zzulVar4, i6) { // from class: com.google.android.gms.internal.gtm.zzuj
            {
                int i7 = 2;
                zzuf zzufVar = null;
                int i8 = 10;
            }
        };
        zzbfz = zzugVar11;
        final zzul zzulVar5 = zzul.BYTE_STRING;
        final String str4 = "BYTES";
        final int i7 = 11;
        zzug zzugVar12 = new zzug(str4, i7, zzulVar5, i6) { // from class: com.google.android.gms.internal.gtm.zzuk
            {
                int i8 = 2;
                zzuf zzufVar = null;
                int i9 = 11;
            }
        };
        zzbga = zzugVar12;
        zzug zzugVar13 = new zzug("UINT32", 12, zzulVar2, 0);
        zzbgb = zzugVar13;
        zzug zzugVar14 = new zzug("ENUM", 13, zzul.ENUM, 0);
        zzbgc = zzugVar14;
        zzug zzugVar15 = new zzug("SFIXED32", 14, zzulVar2, 5);
        zzbgd = zzugVar15;
        zzug zzugVar16 = new zzug("SFIXED64", 15, zzulVar, 1);
        zzbge = zzugVar16;
        zzug zzugVar17 = new zzug("SINT32", 16, zzulVar2, 0);
        zzbgf = zzugVar17;
        zzug zzugVar18 = new zzug("SINT64", 17, zzulVar, 0);
        zzbgg = zzugVar18;
        zzbgj = new zzug[]{zzugVar, zzugVar2, zzugVar3, zzugVar4, zzugVar5, zzugVar6, zzugVar7, zzugVar8, zzugVar9, zzugVar10, zzugVar11, zzugVar12, zzugVar13, zzugVar14, zzugVar15, zzugVar16, zzugVar17, zzugVar18};
    }
}
