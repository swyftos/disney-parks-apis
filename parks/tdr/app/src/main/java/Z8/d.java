package Z8;

import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore;
import jp.tokyodisneyresort.portalapp.ui.experienceshare.ExperienceShareActivity;
import p070x8.U;

/* JADX INFO: compiled from: ExperienceShareActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class d {
    public static void a(ExperienceShareActivity experienceShareActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        experienceShareActivity.androidInjector = dispatchingAndroidInjector;
    }

    public static void b(ExperienceShareActivity experienceShareActivity, p066w8.d dVar) {
        experienceShareActivity.dispatcher = dVar;
    }

    public static void c(ExperienceShareActivity experienceShareActivity, U u) {
        experienceShareActivity.sharedActionCreator = u;
    }

    public static void d(ExperienceShareActivity experienceShareActivity, ExperienceShareScreenStore experienceShareScreenStore) {
        experienceShareActivity.sharedStore = experienceShareScreenStore;
    }
}
