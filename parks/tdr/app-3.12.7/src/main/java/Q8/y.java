package Q8;

import C8.C0744c;
import jp.tokyodisneyresort.portalapp.flux.stores.CreditInfoScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.creditcard.CreditInfoActivity;
import p296w8.C5608w;

/* JADX INFO: compiled from: CreditInfoActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class y {
    public static void a(CreditInfoActivity creditInfoActivity, C5608w c5608w) {
        creditInfoActivity.actionCreator = c5608w;
    }

    public static void b(CreditInfoActivity creditInfoActivity, p283v8.r<C0744c> rVar) {
        creditInfoActivity.asyncDispatcher = rVar;
    }

    public static void c(CreditInfoActivity creditInfoActivity, CreditInfoScreenStoreWrapper creditInfoScreenStoreWrapper) {
        creditInfoActivity.storeWrapper = creditInfoScreenStoreWrapper;
    }
}
