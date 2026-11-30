package com.snap.camerakit.internal;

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
public abstract class k72 {
    private static final /* synthetic */ k72[] $VALUES;
    public static final k72 DEFAULT;
    public static final k72 STRING;

    static {
        k72 k72Var = new k72() { // from class: com.snap.camerakit.internal.in1
        };
        DEFAULT = k72Var;
        k72 k72Var2 = new k72() { // from class: com.snap.camerakit.internal.gx1
        };
        STRING = k72Var2;
        $VALUES = new k72[]{k72Var, k72Var2};
    }

    public k72(String str, int i) {
        super(str, i);
    }

    public static k72 valueOf(String str) {
        return (k72) Enum.valueOf(k72.class, str);
    }

    public static k72[] values() {
        return (k72[]) $VALUES.clone();
    }
}
