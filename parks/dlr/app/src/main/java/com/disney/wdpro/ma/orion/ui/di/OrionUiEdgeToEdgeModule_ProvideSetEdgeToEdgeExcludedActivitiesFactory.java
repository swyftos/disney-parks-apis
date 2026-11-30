package com.disney.wdpro.ma.orion.ui.di;

import android.app.Activity;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionUiEdgeToEdgeModule_ProvideSetEdgeToEdgeExcludedActivitiesFactory implements tk0.e<Set<Class<? extends Activity>>> {

    private static final class InstanceHolder {
        static final OrionUiEdgeToEdgeModule_ProvideSetEdgeToEdgeExcludedActivitiesFactory INSTANCE = new OrionUiEdgeToEdgeModule_ProvideSetEdgeToEdgeExcludedActivitiesFactory();

        private InstanceHolder() {
        }
    }

    public static OrionUiEdgeToEdgeModule_ProvideSetEdgeToEdgeExcludedActivitiesFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<Class<? extends Activity>> provideSetEdgeToEdgeExcludedActivities() {
        return (Set) tk0.i.e(OrionUiEdgeToEdgeModule.provideSetEdgeToEdgeExcludedActivities());
    }

    public Set<Class<? extends Activity>> get() {
        return provideSetEdgeToEdgeExcludedActivities();
    }
}
