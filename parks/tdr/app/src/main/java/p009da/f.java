package p009da;

import jp.tokyodisneyresort.portalapp.flux.stores.PhotoKeyScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photokey.PhotoKeyActivity;
import p066w8.d;
import p070x8.C1731f3;

/* JADX INFO: compiled from: PhotoKeyActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class f {
    public static void a(PhotoKeyActivity photoKeyActivity, C1731f3 c1731f3) {
        photoKeyActivity.actionCreator = c1731f3;
    }

    public static void b(PhotoKeyActivity photoKeyActivity, d dVar) {
        photoKeyActivity.dispatcher = dVar;
    }

    public static void c(PhotoKeyActivity photoKeyActivity, PhotoKeyScreenStore photoKeyScreenStore) {
        photoKeyActivity.store = photoKeyScreenStore;
    }
}
