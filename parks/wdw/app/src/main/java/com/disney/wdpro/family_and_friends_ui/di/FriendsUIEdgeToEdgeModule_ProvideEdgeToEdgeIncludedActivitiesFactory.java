package com.disney.wdpro.family_and_friends_ui.di;

import android.app.Activity;
import java.util.Set;
import jm0.i;

/* JADX INFO: loaded from: classes4.dex */
public final class FriendsUIEdgeToEdgeModule_ProvideEdgeToEdgeIncludedActivitiesFactory implements jm0.e<Set<Class<? extends Activity>>> {

    private static final class InstanceHolder {
        static final FriendsUIEdgeToEdgeModule_ProvideEdgeToEdgeIncludedActivitiesFactory INSTANCE = new FriendsUIEdgeToEdgeModule_ProvideEdgeToEdgeIncludedActivitiesFactory();

        private InstanceHolder() {
        }
    }

    public static FriendsUIEdgeToEdgeModule_ProvideEdgeToEdgeIncludedActivitiesFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<Class<? extends Activity>> provideEdgeToEdgeIncludedActivities() {
        return (Set) i.e(FriendsUIEdgeToEdgeModule.provideEdgeToEdgeIncludedActivities());
    }

    public Set<Class<? extends Activity>> get() {
        return provideEdgeToEdgeIncludedActivities();
    }
}
