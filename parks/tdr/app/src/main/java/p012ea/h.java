package p012ea;

import D8.LocationState;
import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photomap.PhotoMapActivity;
import p066w8.d;
import p066w8.q;
import p070x8.C1736g3;
import p070x8.C1830s1;

/* JADX INFO: compiled from: PhotoMapActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class h {
    public static void a(PhotoMapActivity photoMapActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        photoMapActivity.androidInjector = dispatchingAndroidInjector;
    }

    public static void b(PhotoMapActivity photoMapActivity, d dVar) {
        photoMapActivity.dispatcher = dVar;
    }

    public static void c(PhotoMapActivity photoMapActivity, C1830s1 c1830s1) {
        photoMapActivity.locationActionCreator = c1830s1;
    }

    public static void d(PhotoMapActivity photoMapActivity, q<LocationState> qVar) {
        photoMapActivity.locationDispatcher = qVar;
    }

    public static void e(PhotoMapActivity photoMapActivity, C1736g3 c1736g3) {
        photoMapActivity.sharedActionCreator = c1736g3;
    }

    public static void f(PhotoMapActivity photoMapActivity, PhotoMapScreenStore photoMapScreenStore) {
        photoMapActivity.sharedStore = photoMapScreenStore;
    }
}
