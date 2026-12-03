package P9;

import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photo.PhotoActivity;
import p070x8.C1741h3;

/* JADX INFO: compiled from: PhotoActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class g {
    public static void a(PhotoActivity photoActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        photoActivity.androidInjector = dispatchingAndroidInjector;
    }

    public static void b(PhotoActivity photoActivity, p066w8.d dVar) {
        photoActivity.dispatcher = dVar;
    }

    public static void c(PhotoActivity photoActivity, C1741h3 c1741h3) {
        photoActivity.sharedActionCreator = c1741h3;
    }

    public static void d(PhotoActivity photoActivity, PhotoScreenStore photoScreenStore) {
        photoActivity.sharedStore = photoScreenStore;
    }
}
