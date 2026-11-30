package com.google.zxing.qrcode.decoder;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.google.zxing.qrcode.decoder.f, still in use, count: 1, list:
  (r0v0 com.google.zxing.qrcode.decoder.f) from 0x002e: FILLED_NEW_ARRAY 
  (r1v1 com.google.zxing.qrcode.decoder.f)
  (r0v0 com.google.zxing.qrcode.decoder.f)
  (r3v2 com.google.zxing.qrcode.decoder.f)
  (r2v1 com.google.zxing.qrcode.decoder.f)
 A[WRAPPED] elemType: com.google.zxing.qrcode.decoder.f
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class f {
    L(1),
    M(0),
    Q(3),
    H(2);

    private static final f[] FOR_BITS;
    private final int bits;

    static {
        FOR_BITS = new f[]{fVar, new f(1), fVar, new f(3)};
    }

    private f(int i) {
        super(str, i);
        this.bits = i;
    }

    public static f forBits(int i) {
        if (i >= 0) {
            f[] fVarArr = FOR_BITS;
            if (i < fVarArr.length) {
                return fVarArr[i];
            }
        }
        throw new IllegalArgumentException();
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }

    public int getBits() {
        return this.bits;
    }
}
