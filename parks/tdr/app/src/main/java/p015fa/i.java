package p015fa;

import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photomap.list.PhotoMapListFragment;
import p066w8.d;
import p070x8.C1736g3;
import w7.U;

/* JADX INFO: compiled from: PhotoMapListFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class i {
    public static void a(PhotoMapListFragment photoMapListFragment, d dVar) {
        photoMapListFragment.dispatcher = dVar;
    }

    public static void b(PhotoMapListFragment photoMapListFragment, U u) {
        photoMapListFragment.gaTracker = u;
    }

    public static void c(PhotoMapListFragment photoMapListFragment, LocationStoreWrapper locationStoreWrapper) {
        photoMapListFragment.locationStoreWrapper = locationStoreWrapper;
    }

    public static void d(PhotoMapListFragment photoMapListFragment, C1736g3 c1736g3) {
        photoMapListFragment.sharedActionCreator = c1736g3;
    }

    public static void e(PhotoMapListFragment photoMapListFragment, PhotoMapScreenStore photoMapScreenStore) {
        photoMapListFragment.sharedStore = photoMapScreenStore;
    }
}
