package H8;

import jp.tokyodisneyresort.portalapp.flux.stores.AvatarSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.avatar.AvatarSelectActivity;
import p070x8.C1702a;

/* JADX INFO: compiled from: AvatarSelectActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class m {
    public static void a(AvatarSelectActivity avatarSelectActivity, p066w8.d dVar) {
        avatarSelectActivity.dispatcher = dVar;
    }

    public static void b(AvatarSelectActivity avatarSelectActivity, C1702a c1702a) {
        avatarSelectActivity.sharedActionCreator = c1702a;
    }

    public static void c(AvatarSelectActivity avatarSelectActivity, AvatarSelectScreenStore avatarSelectScreenStore) {
        avatarSelectActivity.sharedStore = avatarSelectScreenStore;
    }
}
