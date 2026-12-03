package p078z9;

import jp.tokyodisneyresort.portalapp.flux.stores.NicknameChangeScreenStore;
import jp.tokyodisneyresort.portalapp.ui.nicknamechange.NicknameChangeActivity;
import p066w8.d;
import p070x8.U2;

/* JADX INFO: compiled from: NicknameChangeActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class j {
    public static void a(NicknameChangeActivity nicknameChangeActivity, U2 u2) {
        nicknameChangeActivity.actionCreator = u2;
    }

    public static void b(NicknameChangeActivity nicknameChangeActivity, d dVar) {
        nicknameChangeActivity.dispatcher = dVar;
    }

    public static void c(NicknameChangeActivity nicknameChangeActivity, NicknameChangeScreenStore nicknameChangeScreenStore) {
        nicknameChangeActivity.store = nicknameChangeScreenStore;
    }
}
