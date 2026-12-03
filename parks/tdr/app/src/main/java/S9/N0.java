package S9;

import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoListFragment;
import p070x8.C1741h3;

/* JADX INFO: compiled from: PhotoListFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class N0 {
    public static void a(PhotoListFragment photoListFragment, p066w8.d dVar) {
        photoListFragment.dispatcher = dVar;
    }

    public static void b(PhotoListFragment photoListFragment, w7.U u) {
        photoListFragment.gaTracker = u;
    }

    public static void c(PhotoListFragment photoListFragment, LocationStoreWrapper locationStoreWrapper) {
        photoListFragment.locationWrapper = locationStoreWrapper;
    }

    public static void d(PhotoListFragment photoListFragment, C1741h3 c1741h3) {
        photoListFragment.sharedActionCreator = c1741h3;
    }

    public static void e(PhotoListFragment photoListFragment, PhotoScreenStore photoScreenStore) {
        photoListFragment.sharedStore = photoScreenStore;
    }
}
