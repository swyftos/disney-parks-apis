package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Enum visitor error
java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
	at jadx.core.dex.visitors.EnumVisitor.searchEnumSuperCtrInsn(EnumVisitor.java:495)
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:473)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class v9 {
    private static final /* synthetic */ v9[] $VALUES;
    public static final v9 IDENTITY;
    public static final v9 LOWER_CASE_WITH_DASHES;
    public static final v9 LOWER_CASE_WITH_DOTS;
    public static final v9 LOWER_CASE_WITH_UNDERSCORES;
    public static final v9 UPPER_CAMEL_CASE;
    public static final v9 UPPER_CAMEL_CASE_WITH_SPACES;

    static {
        v9 v9Var = new v9() { // from class: com.snap.camerakit.internal.mz4
            @Override // com.snap.camerakit.internal.v9
            public final String a(Field field) {
                return field.getName();
            }
        };
        IDENTITY = v9Var;
        v9 v9Var2 = new v9() { // from class: com.snap.camerakit.internal.m95
            @Override // com.snap.camerakit.internal.v9
            public final String a(Field field) {
                return v9.a(field.getName());
            }
        };
        UPPER_CAMEL_CASE = v9Var2;
        v9 v9Var3 = new v9() { // from class: com.snap.camerakit.internal.mj5
            @Override // com.snap.camerakit.internal.v9
            public final String a(Field field) {
                return v9.a(v9.a(field.getName(), Constants.SINGLE_SPACE));
            }
        };
        UPPER_CAMEL_CASE_WITH_SPACES = v9Var3;
        v9 v9Var4 = new v9() { // from class: com.snap.camerakit.internal.jt5
            @Override // com.snap.camerakit.internal.v9
            public final String a(Field field) {
                return v9.a(field.getName(), "_").toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_UNDERSCORES = v9Var4;
        v9 v9Var5 = new v9() { // from class: com.snap.camerakit.internal.k36
            @Override // com.snap.camerakit.internal.v9
            public final String a(Field field) {
                return v9.a(field.getName(), "-").toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_DASHES = v9Var5;
        v9 v9Var6 = new v9() { // from class: com.snap.camerakit.internal.e0
            @Override // com.snap.camerakit.internal.v9
            public final String a(Field field) {
                return v9.a(field.getName(), ".").toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_DOTS = v9Var6;
        $VALUES = new v9[]{v9Var, v9Var2, v9Var3, v9Var4, v9Var5, v9Var6};
    }

    public v9(String str, int i) {
        super(str, i);
    }

    public static String a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt) && sb.length() != 0) {
                sb.append(str2);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static v9 valueOf(String str) {
        return (v9) Enum.valueOf(v9.class, str);
    }

    public static v9[] values() {
        return (v9[]) $VALUES.clone();
    }

    public abstract String a(Field field);

    public static String a(String str) {
        int length = str.length() - 1;
        int i = 0;
        while (!Character.isLetter(str.charAt(i)) && i < length) {
            i++;
        }
        char cCharAt = str.charAt(i);
        if (Character.isUpperCase(cCharAt)) {
            return str;
        }
        char upperCase = Character.toUpperCase(cCharAt);
        if (i == 0) {
            return upperCase + str.substring(1);
        }
        return str.substring(0, i) + upperCase + str.substring(i + 1);
    }
}
