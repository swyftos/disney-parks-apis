package G8;

import jp.tokyodisneyresort.portalapp.flux.stores.AvatarSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.avatar.AvatarSelectActivity;
import p296w8.C5479a;

/* JADX INFO: compiled from: AvatarSelectActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class m {
    public static void a(AvatarSelectActivity avatarSelectActivity, p283v8.d dVar) {
        avatarSelectActivity.dispatcher = dVar;
    }

    public static void b(AvatarSelectActivity avatarSelectActivity, C5479a c5479a) {
        avatarSelectActivity.sharedActionCreator = c5479a;
    }

    public static void c(AvatarSelectActivity avatarSelectActivity, AvatarSelectScreenStore avatarSelectScreenStore) {
        avatarSelectActivity.sharedStore = avatarSelectScreenStore;
    }
}
