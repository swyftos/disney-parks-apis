package p038ca;

import jp.tokyodisneyresort.portalapp.flux.stores.PhotoKeyScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photokey.PhotoKeyActivity;
import p283v8.d;
import p296w8.F3;

/* JADX INFO: compiled from: PhotoKeyActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class f {
    public static void a(PhotoKeyActivity photoKeyActivity, F3 f10) {
        photoKeyActivity.actionCreator = f10;
    }

    public static void b(PhotoKeyActivity photoKeyActivity, d dVar) {
        photoKeyActivity.dispatcher = dVar;
    }

    public static void c(PhotoKeyActivity photoKeyActivity, PhotoKeyScreenStore photoKeyScreenStore) {
        photoKeyActivity.store = photoKeyScreenStore;
    }
}
