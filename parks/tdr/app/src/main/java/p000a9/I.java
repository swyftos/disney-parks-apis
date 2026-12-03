package p000a9;

import jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.experienceshare.group.ExperienceShareGroupMemberListFragment;
import p066w8.d;
import w7.U;

/* JADX INFO: compiled from: ExperienceShareGroupMemberListFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class I {
    public static void a(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, d dVar) {
        experienceShareGroupMemberListFragment.dispatcher = dVar;
    }

    public static void b(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, U u) {
        experienceShareGroupMemberListFragment.gaTracker = u;
    }

    public static void c(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, p070x8.U u) {
        experienceShareGroupMemberListFragment.sharedActionCreator = u;
    }

    public static void d(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, ExperienceShareScreenStore experienceShareScreenStore) {
        experienceShareGroupMemberListFragment.sharedStore = experienceShareScreenStore;
    }

    public static void e(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, UserStoreWrapper userStoreWrapper) {
        experienceShareGroupMemberListFragment.userStoreWrapper = userStoreWrapper;
    }
}
