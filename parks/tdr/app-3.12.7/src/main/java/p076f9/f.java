package p076f9;

import jp.tokyodisneyresort.portalapp.flux.stores.PushLoadingScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fcm.PushLoadingActivity;
import p283v8.d;
import p296w8.T3;

/* JADX INFO: compiled from: PushLoadingActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class f {
    public static void a(PushLoadingActivity pushLoadingActivity, d dVar) {
        pushLoadingActivity.dispatcher = dVar;
    }

    public static void b(PushLoadingActivity pushLoadingActivity, T3 t10) {
        pushLoadingActivity.sharedActionCreator = t10;
    }

    public static void c(PushLoadingActivity pushLoadingActivity, PushLoadingScreenStore pushLoadingScreenStore) {
        pushLoadingActivity.sharedStore = pushLoadingScreenStore;
    }
}
