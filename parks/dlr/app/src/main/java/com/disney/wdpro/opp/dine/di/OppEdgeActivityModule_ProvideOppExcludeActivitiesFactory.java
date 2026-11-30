package com.disney.wdpro.opp.dine.di;

import android.app.Activity;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppEdgeActivityModule_ProvideOppExcludeActivitiesFactory implements tk0.e<Set<Class<? extends Activity>>> {

    private static final class InstanceHolder {
        static final OppEdgeActivityModule_ProvideOppExcludeActivitiesFactory INSTANCE = new OppEdgeActivityModule_ProvideOppExcludeActivitiesFactory();

        private InstanceHolder() {
        }
    }

    public static OppEdgeActivityModule_ProvideOppExcludeActivitiesFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<Class<? extends Activity>> provideOppExcludeActivities() {
        return (Set) tk0.i.e(OppEdgeActivityModule.provideOppExcludeActivities());
    }

    public Set<Class<? extends Activity>> get() {
        return provideOppExcludeActivities();
    }
}
