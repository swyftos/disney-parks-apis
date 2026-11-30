package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.io.Serializable;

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
/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ci {
    private static final /* synthetic */ ci[] $VALUES;
    public static final ci BOOLEAN;
    public static final ci BYTE_STRING;
    public static final ci DOUBLE;
    public static final ci ENUM;
    public static final ci FLOAT;
    public static final ci INT;
    public static final ci LONG;
    public static final ci MESSAGE;
    public static final ci STRING;
    public static final ci VOID;
    private final Class<?> boxedType;
    private final Object defaultDefault;
    private final Class<?> type;

    static {
        ci ciVar = new ci("VOID", 0, Void.class, Void.class, null);
        VOID = ciVar;
        Class cls = Integer.TYPE;
        ci ciVar2 = new ci("INT", 1, cls, Integer.class, 0);
        INT = ciVar2;
        ci ciVar3 = new ci("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = ciVar3;
        ci ciVar4 = new ci("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        FLOAT = ciVar4;
        ci ciVar5 = new ci("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        DOUBLE = ciVar5;
        ci ciVar6 = new ci("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        BOOLEAN = ciVar6;
        ci ciVar7 = new ci("STRING", 6, String.class, String.class, Utils.Str.EMPTY_STRING);
        STRING = ciVar7;
        ci ciVar8 = new ci("BYTE_STRING", 7, cy3.class, cy3.class, cy3.b);
        BYTE_STRING = ciVar8;
        ci ciVar9 = new ci("ENUM", 8, cls, Integer.class, null);
        ENUM = ciVar9;
        ci ciVar10 = new ci("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = ciVar10;
        $VALUES = new ci[]{ciVar, ciVar2, ciVar3, ciVar4, ciVar5, ciVar6, ciVar7, ciVar8, ciVar9, ciVar10};
    }

    public ci(String str, int i, Class cls, Class cls2, Serializable serializable) {
        super(str, i);
        this.type = cls;
        this.boxedType = cls2;
        this.defaultDefault = serializable;
    }

    public static ci valueOf(String str) {
        return (ci) Enum.valueOf(ci.class, str);
    }

    public static ci[] values() {
        return (ci[]) $VALUES.clone();
    }

    public final Class a() {
        return this.boxedType;
    }
}
