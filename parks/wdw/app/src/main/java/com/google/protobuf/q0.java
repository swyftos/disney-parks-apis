package com.google.protobuf;

import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes36.dex */
public final class q0 {
    private static final /* synthetic */ q0[] $VALUES;
    public static final q0 BOOLEAN;
    public static final q0 BYTE_STRING;
    public static final q0 DOUBLE;
    public static final q0 ENUM;
    public static final q0 FLOAT;
    public static final q0 INT;
    public static final q0 LONG;
    public static final q0 MESSAGE;
    public static final q0 STRING;
    public static final q0 VOID;
    private final Class<?> boxedType;
    private final Object defaultDefault;
    private final Class<?> type;

    static {
        q0 q0Var = new q0("VOID", 0, Void.class, Void.class, null);
        VOID = q0Var;
        Class cls = Integer.TYPE;
        q0 q0Var2 = new q0("INT", 1, cls, Integer.class, 0);
        INT = q0Var2;
        q0 q0Var3 = new q0("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = q0Var3;
        q0 q0Var4 = new q0("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA));
        FLOAT = q0Var4;
        q0 q0Var5 = new q0("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        DOUBLE = q0Var5;
        q0 q0Var6 = new q0("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        BOOLEAN = q0Var6;
        q0 q0Var7 = new q0("STRING", 6, String.class, String.class, "");
        STRING = q0Var7;
        q0 q0Var8 = new q0("BYTE_STRING", 7, j.class, j.class, j.b);
        BYTE_STRING = q0Var8;
        q0 q0Var9 = new q0("ENUM", 8, cls, Integer.class, null);
        ENUM = q0Var9;
        q0 q0Var10 = new q0("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = q0Var10;
        $VALUES = new q0[]{q0Var, q0Var2, q0Var3, q0Var4, q0Var5, q0Var6, q0Var7, q0Var8, q0Var9, q0Var10};
    }

    private q0(String str, int i, Class cls, Class cls2, Object obj) {
        super(str, i);
        this.type = cls;
        this.boxedType = cls2;
        this.defaultDefault = obj;
    }

    public static q0 valueOf(String str) {
        return (q0) Enum.valueOf(q0.class, str);
    }

    public static q0[] values() {
        return (q0[]) $VALUES.clone();
    }

    public Class<?> getBoxedType() {
        return this.boxedType;
    }

    public Object getDefaultDefault() {
        return this.defaultDefault;
    }

    public Class<?> getType() {
        return this.type;
    }

    public boolean isValidType(Class<?> cls) {
        return this.type.isAssignableFrom(cls);
    }
}
