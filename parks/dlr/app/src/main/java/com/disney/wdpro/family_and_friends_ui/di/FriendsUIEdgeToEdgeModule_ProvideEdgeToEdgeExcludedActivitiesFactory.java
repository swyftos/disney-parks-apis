package com.disney.wdpro.family_and_friends_ui.di;

import android.app.Activity;
import java.util.Set;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FriendsUIEdgeToEdgeModule_ProvideEdgeToEdgeExcludedActivitiesFactory implements tk0.e<Set<Class<? extends Activity>>> {

    private static final class InstanceHolder {
        static final FriendsUIEdgeToEdgeModule_ProvideEdgeToEdgeExcludedActivitiesFactory INSTANCE = new FriendsUIEdgeToEdgeModule_ProvideEdgeToEdgeExcludedActivitiesFactory();

        private InstanceHolder() {
        }
    }

    public static FriendsUIEdgeToEdgeModule_ProvideEdgeToEdgeExcludedActivitiesFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<Class<? extends Activity>> provideEdgeToEdgeExcludedActivities() {
        return (Set) i.e(FriendsUIEdgeToEdgeModule.provideEdgeToEdgeExcludedActivities());
    }

    public Set<Class<? extends Activity>> get() {
        return provideEdgeToEdgeExcludedActivities();
    }
}
