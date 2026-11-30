package com.disney.wdpro.profile_ui.di;

import android.app.Activity;
import java.util.Set;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileUIEdgeToEdgeModule_ProvideEdgeToEdgeIncludedActivitiesFactory implements e<Set<Class<? extends Activity>>> {

    private static final class InstanceHolder {
        static final ProfileUIEdgeToEdgeModule_ProvideEdgeToEdgeIncludedActivitiesFactory INSTANCE = new ProfileUIEdgeToEdgeModule_ProvideEdgeToEdgeIncludedActivitiesFactory();

        private InstanceHolder() {
        }
    }

    public static ProfileUIEdgeToEdgeModule_ProvideEdgeToEdgeIncludedActivitiesFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<Class<? extends Activity>> provideEdgeToEdgeIncludedActivities() {
        return (Set) i.e(ProfileUIEdgeToEdgeModule.provideEdgeToEdgeIncludedActivities());
    }

    public Set<Class<? extends Activity>> get() {
        return provideEdgeToEdgeIncludedActivities();
    }
}
