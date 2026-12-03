package Q9;

import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photo.authorize.AuthorizeWebViewFragment;
import p070x8.C1741h3;

/* JADX INFO: compiled from: AuthorizeWebViewFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class j {
    public static void a(AuthorizeWebViewFragment authorizeWebViewFragment, p066w8.d dVar) {
        authorizeWebViewFragment.dispatcher = dVar;
    }

    public static void b(AuthorizeWebViewFragment authorizeWebViewFragment, C1741h3 c1741h3) {
        authorizeWebViewFragment.sharedActionCreator = c1741h3;
    }

    public static void c(AuthorizeWebViewFragment authorizeWebViewFragment, PhotoScreenStore photoScreenStore) {
        authorizeWebViewFragment.sharedStore = photoScreenStore;
    }
}
