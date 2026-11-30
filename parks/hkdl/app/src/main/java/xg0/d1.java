package xg0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract /* synthetic */ class d1 {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ah0.b.values().length];
        b = iArr;
        try {
            iArr[ah0.b.VALID.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[ah0.b.INVALID_CARD_NUMBER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            b[ah0.b.INVALID_SECURITY_CODE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            b[ah0.b.INVALID_IBAN.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            b[ah0.b.INVALID_EXPIRY_DATE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            b[ah0.b.CARD_EXPIRED.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            b[ah0.b.REQUIRED_FIELD_MISSING.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        int[] iArr2 = new int[ah0.a.values().length];
        a = iArr2;
        try {
            iArr2[ah0.a.CARD_NUMBER.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            a[ah0.a.EXPIRY_DATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            a[ah0.a.CVV.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            a[ah0.a.OWNER.ordinal()] = 4;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            a[ah0.a.IBAN.ordinal()] = 5;
        } catch (NoSuchFieldError unused12) {
        }
    }
}
