package p006ca;

import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photo.scan.RideShotScanFragment;
import p066w8.d;
import p070x8.C1741h3;
import w7.U;

/* JADX INFO: compiled from: RideShotScanFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class t {
    public static void a(RideShotScanFragment rideShotScanFragment, d dVar) {
        rideShotScanFragment.dispatcher = dVar;
    }

    public static void b(RideShotScanFragment rideShotScanFragment, U u) {
        rideShotScanFragment.gaTracker = u;
    }

    public static void c(RideShotScanFragment rideShotScanFragment, LocationStoreWrapper locationStoreWrapper) {
        rideShotScanFragment.locationStoreWrapper = locationStoreWrapper;
    }

    public static void d(RideShotScanFragment rideShotScanFragment, C1741h3 c1741h3) {
        rideShotScanFragment.sharedActionCreator = c1741h3;
    }

    public static void e(RideShotScanFragment rideShotScanFragment, PhotoScreenStore photoScreenStore) {
        rideShotScanFragment.sharedStore = photoScreenStore;
    }
}
