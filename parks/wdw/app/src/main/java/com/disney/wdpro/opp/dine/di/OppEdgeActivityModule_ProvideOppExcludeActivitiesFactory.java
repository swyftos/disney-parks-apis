package com.disney.wdpro.opp.dine.di;

import android.app.Activity;
import java.util.Set;

/* JADX INFO: loaded from: classes14.dex */
public final class OppEdgeActivityModule_ProvideOppExcludeActivitiesFactory implements jm0.e<Set<Class<? extends Activity>>> {

    private static final class InstanceHolder {
        static final OppEdgeActivityModule_ProvideOppExcludeActivitiesFactory INSTANCE = new OppEdgeActivityModule_ProvideOppExcludeActivitiesFactory();

        private InstanceHolder() {
        }
    }

    public static OppEdgeActivityModule_ProvideOppExcludeActivitiesFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<Class<? extends Activity>> provideOppExcludeActivities() {
        return (Set) jm0.i.e(OppEdgeActivityModule.provideOppExcludeActivities());
    }

    public Set<Class<? extends Activity>> get() {
        return provideOppExcludeActivities();
    }
}
