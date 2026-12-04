package p017g9;

import jp.tokyodisneyresort.portalapp.flux.stores.PushLoadingScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fcm.PushLoadingActivity;
import p066w8.d;
import p070x8.C1837t3;

/* JADX INFO: compiled from: PushLoadingActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class f {
    public static void a(PushLoadingActivity pushLoadingActivity, d dVar) {
        pushLoadingActivity.dispatcher = dVar;
    }

    public static void b(PushLoadingActivity pushLoadingActivity, C1837t3 c1837t3) {
        pushLoadingActivity.sharedActionCreator = c1837t3;
    }

    public static void c(PushLoadingActivity pushLoadingActivity, PushLoadingScreenStore pushLoadingScreenStore) {
        pushLoadingActivity.sharedStore = pushLoadingScreenStore;
    }
}
