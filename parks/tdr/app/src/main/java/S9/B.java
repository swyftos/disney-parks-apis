package S9;

import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PaymentMethodsChangeFragment;
import p070x8.C1741h3;

/* JADX INFO: compiled from: PaymentMethodsChangeFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class B {
    public static void a(PaymentMethodsChangeFragment paymentMethodsChangeFragment, p066w8.d dVar) {
        paymentMethodsChangeFragment.dispatcher = dVar;
    }

    public static void b(PaymentMethodsChangeFragment paymentMethodsChangeFragment, w7.U u) {
        paymentMethodsChangeFragment.gaTracker = u;
    }

    public static void c(PaymentMethodsChangeFragment paymentMethodsChangeFragment, C1741h3 c1741h3) {
        paymentMethodsChangeFragment.sharedActionCreator = c1741h3;
    }

    public static void d(PaymentMethodsChangeFragment paymentMethodsChangeFragment, PhotoScreenStore photoScreenStore) {
        paymentMethodsChangeFragment.sharedStore = photoScreenStore;
    }
}
