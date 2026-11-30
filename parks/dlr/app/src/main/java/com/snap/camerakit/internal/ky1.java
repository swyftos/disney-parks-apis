package com.snap.camerakit.internal;

import java.io.IOException;
import java.math.BigDecimal;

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
public abstract class ky1 {
    private static final /* synthetic */ ky1[] $VALUES;
    public static final ky1 BIG_DECIMAL;
    public static final ky1 DOUBLE;
    public static final ky1 LAZILY_PARSED_NUMBER;
    public static final ky1 LONG_OR_DOUBLE;

    static {
        ky1 ky1Var = new ky1() { // from class: com.snap.camerakit.internal.mu0
            @Override // com.snap.camerakit.internal.ky1
            public final Number a(yx4 yx4Var) {
                return Double.valueOf(yx4Var.r0());
            }
        };
        DOUBLE = ky1Var;
        ky1 ky1Var2 = new ky1() { // from class: com.snap.camerakit.internal.f41
            @Override // com.snap.camerakit.internal.ky1
            public final Number a(yx4 yx4Var) {
                return new d32(yx4Var.b());
            }
        };
        LAZILY_PARSED_NUMBER = ky1Var2;
        ky1 ky1Var3 = new ky1() { // from class: com.snap.camerakit.internal.ge1
            @Override // com.snap.camerakit.internal.ky1
            public final Number a(yx4 yx4Var) throws IOException {
                String strB = yx4Var.b();
                try {
                    try {
                        return Long.valueOf(Long.parseLong(strB));
                    } catch (NumberFormatException unused) {
                        Double dValueOf = Double.valueOf(strB);
                        if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                            if (!yx4Var.b) {
                                throw new jt4("JSON forbids NaN and infinities: " + dValueOf + "; at path " + yx4Var.k0());
                            }
                        }
                        return dValueOf;
                    }
                } catch (NumberFormatException e) {
                    throw new eg3("Cannot parse " + strB + "; at path " + yx4Var.k0(), e);
                }
            }
        };
        LONG_OR_DOUBLE = ky1Var3;
        ky1 ky1Var4 = new ky1() { // from class: com.snap.camerakit.internal.mo1
            @Override // com.snap.camerakit.internal.ky1
            public final Number a(yx4 yx4Var) throws IOException {
                String strB = yx4Var.b();
                try {
                    return new BigDecimal(strB);
                } catch (NumberFormatException e) {
                    throw new eg3("Cannot parse " + strB + "; at path " + yx4Var.k0(), e);
                }
            }
        };
        BIG_DECIMAL = ky1Var4;
        $VALUES = new ky1[]{ky1Var, ky1Var2, ky1Var3, ky1Var4};
    }

    public ky1(String str, int i) {
        super(str, i);
    }

    public static ky1 valueOf(String str) {
        return (ky1) Enum.valueOf(ky1.class, str);
    }

    public static ky1[] values() {
        return (ky1[]) $VALUES.clone();
    }

    public abstract Number a(yx4 yx4Var);
}
