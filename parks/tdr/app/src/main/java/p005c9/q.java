package p005c9;

import jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.experienceshare.roomkey.ExperienceShareRoomKeyUserListFragment;
import p066w8.d;
import w7.U;

/* JADX INFO: compiled from: ExperienceShareRoomKeyUserListFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class q {
    public static void a(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, d dVar) {
        experienceShareRoomKeyUserListFragment.dispatcher = dVar;
    }

    public static void b(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, U u) {
        experienceShareRoomKeyUserListFragment.gaTracker = u;
    }

    public static void c(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, p070x8.U u) {
        experienceShareRoomKeyUserListFragment.sharedActionCreator = u;
    }

    public static void d(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, ExperienceShareScreenStore experienceShareScreenStore) {
        experienceShareRoomKeyUserListFragment.sharedStore = experienceShareScreenStore;
    }

    public static void e(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, UserStoreWrapper userStoreWrapper) {
        experienceShareRoomKeyUserListFragment.userStoreWrapper = userStoreWrapper;
    }
}
