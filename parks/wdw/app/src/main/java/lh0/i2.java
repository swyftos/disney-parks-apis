package lh0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i2 {
    public static int a(com.microblink.blinkcard.entities.recognizers.blinkcard.c cVar) {
        switch (d.a[cVar.ordinal()]) {
            case 1:
                return wg0.f.mb_ic_unionpay;
            case 2:
                return wg0.f.mb_ic_diners_club;
            case 3:
                return wg0.f.mb_ic_discover;
            case 4:
                return wg0.f.mb_ic_jcb;
            case 5:
                return wg0.f.mb_ic_maestro;
            case 6:
                return wg0.f.mb_ic_mastercard;
            case 7:
                return wg0.f.mb_ic_visa;
            default:
                return wg0.f.mb_ic_default_card;
        }
    }
}
