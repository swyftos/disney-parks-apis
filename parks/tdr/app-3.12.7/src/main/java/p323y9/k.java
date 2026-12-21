package p323y9;

import jp.tokyodisneyresort.portalapp.flux.stores.NicknameChangeScreenStore;
import jp.tokyodisneyresort.portalapp.ui.nicknamechange.NicknameChangeActivity;
import p283v8.d;
import p296w8.C5602u3;

/* JADX INFO: compiled from: NicknameChangeActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class k {
    public static void a(NicknameChangeActivity nicknameChangeActivity, C5602u3 c5602u3) {
        nicknameChangeActivity.actionCreator = c5602u3;
    }

    public static void b(NicknameChangeActivity nicknameChangeActivity, d dVar) {
        nicknameChangeActivity.dispatcher = dVar;
    }

    public static void c(NicknameChangeActivity nicknameChangeActivity, NicknameChangeScreenStore nicknameChangeScreenStore) {
        nicknameChangeActivity.store = nicknameChangeScreenStore;
    }
}
