package R8;

import D8.C0301c;
import jp.tokyodisneyresort.portalapp.flux.stores.CreditInfoScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.creditcard.CreditInfoActivity;
import p070x8.C1848w;

/* JADX INFO: compiled from: CreditInfoActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class y {
    public static void a(CreditInfoActivity creditInfoActivity, C1848w c1848w) {
        creditInfoActivity.actionCreator = c1848w;
    }

    public static void b(CreditInfoActivity creditInfoActivity, p066w8.q<C0301c> qVar) {
        creditInfoActivity.asyncDispatcher = qVar;
    }

    public static void c(CreditInfoActivity creditInfoActivity, CreditInfoScreenStoreWrapper creditInfoScreenStoreWrapper) {
        creditInfoActivity.storeWrapper = creditInfoScreenStoreWrapper;
    }
}
