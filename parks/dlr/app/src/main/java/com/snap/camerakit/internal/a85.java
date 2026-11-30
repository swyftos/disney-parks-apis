package com.snap.camerakit.internal;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT64' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class a85 {
    private static final /* synthetic */ a85[] $VALUES;
    public static final a85 BOOL;
    public static final a85 BYTES;
    public static final a85 DOUBLE;
    public static final a85 ENUM;
    public static final a85 FIXED32;
    public static final a85 FIXED64;
    public static final a85 FLOAT;
    public static final a85 GROUP;
    public static final a85 INT32;
    public static final a85 INT64;
    public static final a85 MESSAGE;
    public static final a85 SFIXED32;
    public static final a85 SFIXED64;
    public static final a85 SINT32;
    public static final a85 SINT64;
    public static final a85 STRING;
    public static final a85 UINT32;
    public static final a85 UINT64;
    private final ai5 javaType;
    private final int wireType;

    static {
        a85 a85Var = new a85("DOUBLE", 0, ai5.DOUBLE, 1);
        DOUBLE = a85Var;
        a85 a85Var2 = new a85("FLOAT", 1, ai5.FLOAT, 5);
        FLOAT = a85Var2;
        ai5 ai5Var = ai5.LONG;
        a85 a85Var3 = new a85("INT64", 2, ai5Var, 0);
        INT64 = a85Var3;
        a85 a85Var4 = new a85("UINT64", 3, ai5Var, 0);
        UINT64 = a85Var4;
        ai5 ai5Var2 = ai5.INT;
        a85 a85Var5 = new a85("INT32", 4, ai5Var2, 0);
        INT32 = a85Var5;
        a85 a85Var6 = new a85("FIXED64", 5, ai5Var, 1);
        FIXED64 = a85Var6;
        a85 a85Var7 = new a85("FIXED32", 6, ai5Var2, 5);
        FIXED32 = a85Var7;
        a85 a85Var8 = new a85("BOOL", 7, ai5.BOOLEAN, 0);
        BOOL = a85Var8;
        final ai5 ai5Var3 = ai5.STRING;
        a85 a85Var9 = new a85(ai5Var3) { // from class: com.snap.camerakit.internal.p14
        };
        STRING = a85Var9;
        final ai5 ai5Var4 = ai5.MESSAGE;
        a85 a85Var10 = new a85(ai5Var4) { // from class: com.snap.camerakit.internal.vb4
        };
        GROUP = a85Var10;
        a85 a85Var11 = new a85(ai5Var4) { // from class: com.snap.camerakit.internal.co4
        };
        MESSAGE = a85Var11;
        final ai5 ai5Var5 = ai5.BYTE_STRING;
        a85 a85Var12 = new a85(ai5Var5) { // from class: com.snap.camerakit.internal.by4
        };
        BYTES = a85Var12;
        a85 a85Var13 = new a85("UINT32", 12, ai5Var2, 0);
        UINT32 = a85Var13;
        a85 a85Var14 = new a85("ENUM", 13, ai5.ENUM, 0);
        ENUM = a85Var14;
        a85 a85Var15 = new a85("SFIXED32", 14, ai5Var2, 5);
        SFIXED32 = a85Var15;
        a85 a85Var16 = new a85("SFIXED64", 15, ai5Var, 1);
        SFIXED64 = a85Var16;
        a85 a85Var17 = new a85("SINT32", 16, ai5Var2, 0);
        SINT32 = a85Var17;
        a85 a85Var18 = new a85("SINT64", 17, ai5Var, 0);
        SINT64 = a85Var18;
        $VALUES = new a85[]{a85Var, a85Var2, a85Var3, a85Var4, a85Var5, a85Var6, a85Var7, a85Var8, a85Var9, a85Var10, a85Var11, a85Var12, a85Var13, a85Var14, a85Var15, a85Var16, a85Var17, a85Var18};
    }

    public a85(String str, int i, ai5 ai5Var, int i2) {
        super(str, i);
        this.javaType = ai5Var;
        this.wireType = i2;
    }

    public static a85 valueOf(String str) {
        return (a85) Enum.valueOf(a85.class, str);
    }

    public static a85[] values() {
        return (a85[]) $VALUES.clone();
    }

    public final ai5 a() {
        return this.javaType;
    }

    public final int b() {
        return this.wireType;
    }

    public a85(String str, int i, ai5 ai5Var, int i2, int i3) {
        super(str, i);
        this.javaType = ai5Var;
        this.wireType = i2;
    }
}
