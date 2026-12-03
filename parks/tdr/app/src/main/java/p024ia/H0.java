package p024ia;

import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessPurchaseAgreementFragment;
import p066w8.d;
import p070x8.C1802o3;
import w7.U;

/* JADX INFO: compiled from: PremierAccessPurchaseAgreementFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class H0 {
    public static void a(PremierAccessPurchaseAgreementFragment premierAccessPurchaseAgreementFragment, C1802o3 c1802o3) {
        premierAccessPurchaseAgreementFragment.actionCreator = c1802o3;
    }

    public static void b(PremierAccessPurchaseAgreementFragment premierAccessPurchaseAgreementFragment, d dVar) {
        premierAccessPurchaseAgreementFragment.dispatcher = dVar;
    }

    public static void c(PremierAccessPurchaseAgreementFragment premierAccessPurchaseAgreementFragment, U u) {
        premierAccessPurchaseAgreementFragment.gaTracker = u;
    }

    public static void d(PremierAccessPurchaseAgreementFragment premierAccessPurchaseAgreementFragment, PremierAccessScreenStore premierAccessScreenStore) {
        premierAccessPurchaseAgreementFragment.sharedStore = premierAccessScreenStore;
    }
}
