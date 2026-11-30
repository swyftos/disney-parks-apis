package xg0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract /* synthetic */ class d {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[com.microblink.blinkcard.entities.recognizers.blinkcard.c.values().length];
        a = iArr;
        try {
            iArr[com.microblink.blinkcard.entities.recognizers.blinkcard.c.ChinaUnionPay.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[com.microblink.blinkcard.entities.recognizers.blinkcard.c.Diners.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[com.microblink.blinkcard.entities.recognizers.blinkcard.c.DiscoverCard.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[com.microblink.blinkcard.entities.recognizers.blinkcard.c.Jcb.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[com.microblink.blinkcard.entities.recognizers.blinkcard.c.Maestro.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[com.microblink.blinkcard.entities.recognizers.blinkcard.c.Mastercard.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[com.microblink.blinkcard.entities.recognizers.blinkcard.c.Visa.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
