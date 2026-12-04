package p018ga;

import D8.LocationState;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photomap.map.PhotoMapFragment;
import p066w8.d;
import p066w8.q;
import p070x8.C1736g3;
import p070x8.C1830s1;
import w7.U;

/* JADX INFO: compiled from: PhotoMapFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class n {
    public static void a(PhotoMapFragment photoMapFragment, d dVar) {
        photoMapFragment.dispatcher = dVar;
    }

    public static void b(PhotoMapFragment photoMapFragment, U u) {
        photoMapFragment.gaTracker = u;
    }

    public static void c(PhotoMapFragment photoMapFragment, C1830s1 c1830s1) {
        photoMapFragment.locationActionCreator = c1830s1;
    }

    public static void d(PhotoMapFragment photoMapFragment, q<LocationState> qVar) {
        photoMapFragment.locationDispatcher = qVar;
    }

    public static void e(PhotoMapFragment photoMapFragment, LocationStoreWrapper locationStoreWrapper) {
        photoMapFragment.locationStoreWrapper = locationStoreWrapper;
    }

    public static void f(PhotoMapFragment photoMapFragment, C1736g3 c1736g3) {
        photoMapFragment.sharedActionCreator = c1736g3;
    }

    public static void g(PhotoMapFragment photoMapFragment, PhotoMapScreenStore photoMapScreenStore) {
        photoMapFragment.sharedStore = photoMapScreenStore;
    }
}
