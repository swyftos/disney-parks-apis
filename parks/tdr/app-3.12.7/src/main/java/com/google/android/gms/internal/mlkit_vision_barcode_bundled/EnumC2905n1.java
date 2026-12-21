package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class EnumC2905n1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC2905n1 f28639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC2905n1 f28640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC2905n1 f28641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC2905n1 f28642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC2905n1 f28643f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC2905n1 f28644g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC2905n1 f28645h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC2905n1 f28646i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final EnumC2905n1 f28647j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final EnumC2905n1 f28648k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ EnumC2905n1[] f28649l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f28650a;

    static {
        EnumC2905n1 enumC2905n1 = new EnumC2905n1("VOID", 0, Void.class, Void.class, null);
        f28639b = enumC2905n1;
        Class cls = Integer.TYPE;
        EnumC2905n1 enumC2905n2 = new EnumC2905n1("INT", 1, cls, Integer.class, 0);
        f28640c = enumC2905n2;
        EnumC2905n1 enumC2905n3 = new EnumC2905n1("LONG", 2, Long.TYPE, Long.class, 0L);
        f28641d = enumC2905n3;
        EnumC2905n1 enumC2905n4 = new EnumC2905n1("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f28642e = enumC2905n4;
        EnumC2905n1 enumC2905n5 = new EnumC2905n1("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f28643f = enumC2905n5;
        EnumC2905n1 enumC2905n6 = new EnumC2905n1("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f28644g = enumC2905n6;
        EnumC2905n1 enumC2905n7 = new EnumC2905n1("STRING", 6, String.class, String.class, "");
        f28645h = enumC2905n7;
        EnumC2905n1 enumC2905n8 = new EnumC2905n1("BYTE_STRING", 7, D0.class, D0.class, D0.f27767b);
        f28646i = enumC2905n8;
        EnumC2905n1 enumC2905n9 = new EnumC2905n1("ENUM", 8, cls, Integer.class, null);
        f28647j = enumC2905n9;
        EnumC2905n1 enumC2905n10 = new EnumC2905n1("MESSAGE", 9, Object.class, Object.class, null);
        f28648k = enumC2905n10;
        f28649l = new EnumC2905n1[]{enumC2905n1, enumC2905n2, enumC2905n3, enumC2905n4, enumC2905n5, enumC2905n6, enumC2905n7, enumC2905n8, enumC2905n9, enumC2905n10};
    }

    private EnumC2905n1(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.f28650a = cls2;
    }

    public static EnumC2905n1[] values() {
        return (EnumC2905n1[]) f28649l.clone();
    }

    public final Class a() {
        return this.f28650a;
    }
}
