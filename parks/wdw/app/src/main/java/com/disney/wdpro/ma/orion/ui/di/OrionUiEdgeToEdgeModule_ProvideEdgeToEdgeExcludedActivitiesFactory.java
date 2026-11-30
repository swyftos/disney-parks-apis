package com.disney.wdpro.ma.orion.ui.di;

import android.app.Activity;
import java.util.Set;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionUiEdgeToEdgeModule_ProvideEdgeToEdgeExcludedActivitiesFactory implements jm0.e<Set<Class<? extends Activity>>> {

    private static final class InstanceHolder {
        static final OrionUiEdgeToEdgeModule_ProvideEdgeToEdgeExcludedActivitiesFactory INSTANCE = new OrionUiEdgeToEdgeModule_ProvideEdgeToEdgeExcludedActivitiesFactory();

        private InstanceHolder() {
        }
    }

    public static OrionUiEdgeToEdgeModule_ProvideEdgeToEdgeExcludedActivitiesFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<Class<? extends Activity>> provideEdgeToEdgeExcludedActivities() {
        return (Set) jm0.i.e(OrionUiEdgeToEdgeModule.provideEdgeToEdgeExcludedActivities());
    }

    public Set<Class<? extends Activity>> get() {
        return provideEdgeToEdgeExcludedActivities();
    }
}
