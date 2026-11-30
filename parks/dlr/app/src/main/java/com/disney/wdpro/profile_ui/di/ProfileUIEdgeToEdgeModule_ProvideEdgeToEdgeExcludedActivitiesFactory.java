package com.disney.wdpro.profile_ui.di;

import android.app.Activity;
import java.util.Set;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileUIEdgeToEdgeModule_ProvideEdgeToEdgeExcludedActivitiesFactory implements e<Set<Class<? extends Activity>>> {

    private static final class InstanceHolder {
        static final ProfileUIEdgeToEdgeModule_ProvideEdgeToEdgeExcludedActivitiesFactory INSTANCE = new ProfileUIEdgeToEdgeModule_ProvideEdgeToEdgeExcludedActivitiesFactory();

        private InstanceHolder() {
        }
    }

    public static ProfileUIEdgeToEdgeModule_ProvideEdgeToEdgeExcludedActivitiesFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<Class<? extends Activity>> provideEdgeToEdgeExcludedActivities() {
        return (Set) i.e(ProfileUIEdgeToEdgeModule.provideEdgeToEdgeExcludedActivities());
    }

    public Set<Class<? extends Activity>> get() {
        return provideEdgeToEdgeExcludedActivities();
    }
}
