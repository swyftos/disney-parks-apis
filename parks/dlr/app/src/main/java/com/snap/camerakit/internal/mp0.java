package com.snap.camerakit.internal;

import java.lang.reflect.Type;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DOUBLE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mp0 {
    private static final /* synthetic */ mp0[] $VALUES;
    public static final mp0 BOOL;
    public static final mp0 BOOL_LIST;
    public static final mp0 BOOL_LIST_PACKED;
    public static final mp0 BYTES;
    public static final mp0 BYTES_LIST;
    public static final mp0 DOUBLE;
    public static final mp0 DOUBLE_LIST;
    public static final mp0 DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final mp0 ENUM;
    public static final mp0 ENUM_LIST;
    public static final mp0 ENUM_LIST_PACKED;
    public static final mp0 FIXED32;
    public static final mp0 FIXED32_LIST;
    public static final mp0 FIXED32_LIST_PACKED;
    public static final mp0 FIXED64;
    public static final mp0 FIXED64_LIST;
    public static final mp0 FIXED64_LIST_PACKED;
    public static final mp0 FLOAT;
    public static final mp0 FLOAT_LIST;
    public static final mp0 FLOAT_LIST_PACKED;
    public static final mp0 GROUP;
    public static final mp0 GROUP_LIST;
    public static final mp0 INT32;
    public static final mp0 INT32_LIST;
    public static final mp0 INT32_LIST_PACKED;
    public static final mp0 INT64;
    public static final mp0 INT64_LIST;
    public static final mp0 INT64_LIST_PACKED;
    public static final mp0 MAP;
    public static final mp0 MESSAGE;
    public static final mp0 MESSAGE_LIST;
    public static final mp0 SFIXED32;
    public static final mp0 SFIXED32_LIST;
    public static final mp0 SFIXED32_LIST_PACKED;
    public static final mp0 SFIXED64;
    public static final mp0 SFIXED64_LIST;
    public static final mp0 SFIXED64_LIST_PACKED;
    public static final mp0 SINT32;
    public static final mp0 SINT32_LIST;
    public static final mp0 SINT32_LIST_PACKED;
    public static final mp0 SINT64;
    public static final mp0 SINT64_LIST;
    public static final mp0 SINT64_LIST_PACKED;
    public static final mp0 STRING;
    public static final mp0 STRING_LIST;
    public static final mp0 UINT32;
    public static final mp0 UINT32_LIST;
    public static final mp0 UINT32_LIST_PACKED;
    public static final mp0 UINT64;
    public static final mp0 UINT64_LIST;
    public static final mp0 UINT64_LIST_PACKED;
    private static final mp0[] VALUES;
    private final af0 collection;
    private final Class<?> elementType;
    private final int id;
    private final ci javaType;
    private final boolean primitiveScalar;

    static {
        af0 af0Var = af0.SCALAR;
        ci ciVar = ci.DOUBLE;
        mp0 mp0Var = new mp0("DOUBLE", 0, 0, af0Var, ciVar);
        DOUBLE = mp0Var;
        ci ciVar2 = ci.FLOAT;
        mp0 mp0Var2 = new mp0("FLOAT", 1, 1, af0Var, ciVar2);
        FLOAT = mp0Var2;
        ci ciVar3 = ci.LONG;
        mp0 mp0Var3 = new mp0("INT64", 2, 2, af0Var, ciVar3);
        INT64 = mp0Var3;
        mp0 mp0Var4 = new mp0("UINT64", 3, 3, af0Var, ciVar3);
        UINT64 = mp0Var4;
        ci ciVar4 = ci.INT;
        mp0 mp0Var5 = new mp0("INT32", 4, 4, af0Var, ciVar4);
        INT32 = mp0Var5;
        mp0 mp0Var6 = new mp0("FIXED64", 5, 5, af0Var, ciVar3);
        FIXED64 = mp0Var6;
        mp0 mp0Var7 = new mp0("FIXED32", 6, 6, af0Var, ciVar4);
        FIXED32 = mp0Var7;
        ci ciVar5 = ci.BOOLEAN;
        mp0 mp0Var8 = new mp0("BOOL", 7, 7, af0Var, ciVar5);
        BOOL = mp0Var8;
        ci ciVar6 = ci.STRING;
        mp0 mp0Var9 = new mp0("STRING", 8, 8, af0Var, ciVar6);
        STRING = mp0Var9;
        ci ciVar7 = ci.MESSAGE;
        mp0 mp0Var10 = new mp0("MESSAGE", 9, 9, af0Var, ciVar7);
        MESSAGE = mp0Var10;
        ci ciVar8 = ci.BYTE_STRING;
        mp0 mp0Var11 = new mp0("BYTES", 10, 10, af0Var, ciVar8);
        BYTES = mp0Var11;
        mp0 mp0Var12 = new mp0("UINT32", 11, 11, af0Var, ciVar4);
        UINT32 = mp0Var12;
        ci ciVar9 = ci.ENUM;
        mp0 mp0Var13 = new mp0("ENUM", 12, 12, af0Var, ciVar9);
        ENUM = mp0Var13;
        mp0 mp0Var14 = new mp0("SFIXED32", 13, 13, af0Var, ciVar4);
        SFIXED32 = mp0Var14;
        mp0 mp0Var15 = new mp0("SFIXED64", 14, 14, af0Var, ciVar3);
        SFIXED64 = mp0Var15;
        mp0 mp0Var16 = new mp0("SINT32", 15, 15, af0Var, ciVar4);
        SINT32 = mp0Var16;
        mp0 mp0Var17 = new mp0("SINT64", 16, 16, af0Var, ciVar3);
        SINT64 = mp0Var17;
        mp0 mp0Var18 = new mp0("GROUP", 17, 17, af0Var, ciVar7);
        GROUP = mp0Var18;
        af0 af0Var2 = af0.VECTOR;
        mp0 mp0Var19 = new mp0("DOUBLE_LIST", 18, 18, af0Var2, ciVar);
        DOUBLE_LIST = mp0Var19;
        mp0 mp0Var20 = new mp0("FLOAT_LIST", 19, 19, af0Var2, ciVar2);
        FLOAT_LIST = mp0Var20;
        mp0 mp0Var21 = new mp0("INT64_LIST", 20, 20, af0Var2, ciVar3);
        INT64_LIST = mp0Var21;
        mp0 mp0Var22 = new mp0("UINT64_LIST", 21, 21, af0Var2, ciVar3);
        UINT64_LIST = mp0Var22;
        mp0 mp0Var23 = new mp0("INT32_LIST", 22, 22, af0Var2, ciVar4);
        INT32_LIST = mp0Var23;
        mp0 mp0Var24 = new mp0("FIXED64_LIST", 23, 23, af0Var2, ciVar3);
        FIXED64_LIST = mp0Var24;
        mp0 mp0Var25 = new mp0("FIXED32_LIST", 24, 24, af0Var2, ciVar4);
        FIXED32_LIST = mp0Var25;
        mp0 mp0Var26 = new mp0("BOOL_LIST", 25, 25, af0Var2, ciVar5);
        BOOL_LIST = mp0Var26;
        mp0 mp0Var27 = new mp0("STRING_LIST", 26, 26, af0Var2, ciVar6);
        STRING_LIST = mp0Var27;
        mp0 mp0Var28 = new mp0("MESSAGE_LIST", 27, 27, af0Var2, ciVar7);
        MESSAGE_LIST = mp0Var28;
        mp0 mp0Var29 = new mp0("BYTES_LIST", 28, 28, af0Var2, ciVar8);
        BYTES_LIST = mp0Var29;
        mp0 mp0Var30 = new mp0("UINT32_LIST", 29, 29, af0Var2, ciVar4);
        UINT32_LIST = mp0Var30;
        mp0 mp0Var31 = new mp0("ENUM_LIST", 30, 30, af0Var2, ciVar9);
        ENUM_LIST = mp0Var31;
        mp0 mp0Var32 = new mp0("SFIXED32_LIST", 31, 31, af0Var2, ciVar4);
        SFIXED32_LIST = mp0Var32;
        mp0 mp0Var33 = new mp0("SFIXED64_LIST", 32, 32, af0Var2, ciVar3);
        SFIXED64_LIST = mp0Var33;
        mp0 mp0Var34 = new mp0("SINT32_LIST", 33, 33, af0Var2, ciVar4);
        SINT32_LIST = mp0Var34;
        mp0 mp0Var35 = new mp0("SINT64_LIST", 34, 34, af0Var2, ciVar3);
        SINT64_LIST = mp0Var35;
        af0 af0Var3 = af0.PACKED_VECTOR;
        mp0 mp0Var36 = new mp0("DOUBLE_LIST_PACKED", 35, 35, af0Var3, ciVar);
        DOUBLE_LIST_PACKED = mp0Var36;
        mp0 mp0Var37 = new mp0("FLOAT_LIST_PACKED", 36, 36, af0Var3, ciVar2);
        FLOAT_LIST_PACKED = mp0Var37;
        mp0 mp0Var38 = new mp0("INT64_LIST_PACKED", 37, 37, af0Var3, ciVar3);
        INT64_LIST_PACKED = mp0Var38;
        mp0 mp0Var39 = new mp0("UINT64_LIST_PACKED", 38, 38, af0Var3, ciVar3);
        UINT64_LIST_PACKED = mp0Var39;
        mp0 mp0Var40 = new mp0("INT32_LIST_PACKED", 39, 39, af0Var3, ciVar4);
        INT32_LIST_PACKED = mp0Var40;
        mp0 mp0Var41 = new mp0("FIXED64_LIST_PACKED", 40, 40, af0Var3, ciVar3);
        FIXED64_LIST_PACKED = mp0Var41;
        mp0 mp0Var42 = new mp0("FIXED32_LIST_PACKED", 41, 41, af0Var3, ciVar4);
        FIXED32_LIST_PACKED = mp0Var42;
        mp0 mp0Var43 = new mp0("BOOL_LIST_PACKED", 42, 42, af0Var3, ciVar5);
        BOOL_LIST_PACKED = mp0Var43;
        mp0 mp0Var44 = new mp0("UINT32_LIST_PACKED", 43, 43, af0Var3, ciVar4);
        UINT32_LIST_PACKED = mp0Var44;
        mp0 mp0Var45 = new mp0("ENUM_LIST_PACKED", 44, 44, af0Var3, ciVar9);
        ENUM_LIST_PACKED = mp0Var45;
        mp0 mp0Var46 = new mp0("SFIXED32_LIST_PACKED", 45, 45, af0Var3, ciVar4);
        SFIXED32_LIST_PACKED = mp0Var46;
        mp0 mp0Var47 = new mp0("SFIXED64_LIST_PACKED", 46, 46, af0Var3, ciVar3);
        SFIXED64_LIST_PACKED = mp0Var47;
        mp0 mp0Var48 = new mp0("SINT32_LIST_PACKED", 47, 47, af0Var3, ciVar4);
        SINT32_LIST_PACKED = mp0Var48;
        mp0 mp0Var49 = new mp0("SINT64_LIST_PACKED", 48, 48, af0Var3, ciVar3);
        SINT64_LIST_PACKED = mp0Var49;
        mp0 mp0Var50 = new mp0("GROUP_LIST", 49, 49, af0Var2, ciVar7);
        GROUP_LIST = mp0Var50;
        mp0 mp0Var51 = new mp0("MAP", 50, 50, af0.MAP, ci.VOID);
        MAP = mp0Var51;
        $VALUES = new mp0[]{mp0Var, mp0Var2, mp0Var3, mp0Var4, mp0Var5, mp0Var6, mp0Var7, mp0Var8, mp0Var9, mp0Var10, mp0Var11, mp0Var12, mp0Var13, mp0Var14, mp0Var15, mp0Var16, mp0Var17, mp0Var18, mp0Var19, mp0Var20, mp0Var21, mp0Var22, mp0Var23, mp0Var24, mp0Var25, mp0Var26, mp0Var27, mp0Var28, mp0Var29, mp0Var30, mp0Var31, mp0Var32, mp0Var33, mp0Var34, mp0Var35, mp0Var36, mp0Var37, mp0Var38, mp0Var39, mp0Var40, mp0Var41, mp0Var42, mp0Var43, mp0Var44, mp0Var45, mp0Var46, mp0Var47, mp0Var48, mp0Var49, mp0Var50, mp0Var51};
        EMPTY_TYPES = new Type[0];
        mp0[] mp0VarArrValues = values();
        VALUES = new mp0[mp0VarArrValues.length];
        for (mp0 mp0Var52 : mp0VarArrValues) {
            VALUES[mp0Var52.id] = mp0Var52;
        }
    }

    public mp0(String str, int i, int i2, af0 af0Var, ci ciVar) {
        int i3;
        super(str, i);
        this.id = i2;
        this.collection = af0Var;
        this.javaType = ciVar;
        int i4 = d50.a[af0Var.ordinal()];
        if (i4 == 1 || i4 == 2) {
            this.elementType = ciVar.a();
        } else {
            this.elementType = null;
        }
        this.primitiveScalar = (af0Var != af0.SCALAR || (i3 = d50.b[ciVar.ordinal()]) == 1 || i3 == 2 || i3 == 3) ? false : true;
    }

    public static mp0 valueOf(String str) {
        return (mp0) Enum.valueOf(mp0.class, str);
    }

    public static mp0[] values() {
        return (mp0[]) $VALUES.clone();
    }

    public final int a() {
        return this.id;
    }
}
