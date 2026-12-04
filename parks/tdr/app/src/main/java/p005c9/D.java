package p005c9;

import jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore;
import jp.tokyodisneyresort.portalapp.ui.experienceshare.roomkey.ExperienceShareRoomKeyUserSelectFragment;
import p066w8.d;
import w7.U;

/* JADX INFO: compiled from: ExperienceShareRoomKeyUserSelectFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class D {
    public static void a(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, d dVar) {
        experienceShareRoomKeyUserSelectFragment.dispatcher = dVar;
    }

    public static void b(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, U u) {
        experienceShareRoomKeyUserSelectFragment.gaTracker = u;
    }

    public static void c(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, p070x8.U u) {
        experienceShareRoomKeyUserSelectFragment.sharedActionCreator = u;
    }

    public static void d(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, ExperienceShareScreenStore experienceShareScreenStore) {
        experienceShareRoomKeyUserSelectFragment.sharedStore = experienceShareScreenStore;
    }
}
