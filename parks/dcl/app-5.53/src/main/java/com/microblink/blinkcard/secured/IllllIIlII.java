package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.entities.recognizers.blinkcard.Issuer;
import com.microblink.blinkcard.library.R;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class IllllIIlII {
    public static int llIIlIlIIl(Issuer issuer) {
        switch (IIIIIlIIII.llIIlIlIIl[issuer.ordinal()]) {
            case 1:
                return R.drawable.mb_ic_unionpay;
            case 2:
                return R.drawable.mb_ic_diners_club;
            case 3:
                return R.drawable.mb_ic_discover;
            case 4:
                return R.drawable.mb_ic_jcb;
            case 5:
                return R.drawable.mb_ic_maestro;
            case 6:
                return R.drawable.mb_ic_mastercard;
            case 7:
                return R.drawable.mb_ic_visa;
            default:
                return R.drawable.mb_ic_default_card;
        }
    }
}
