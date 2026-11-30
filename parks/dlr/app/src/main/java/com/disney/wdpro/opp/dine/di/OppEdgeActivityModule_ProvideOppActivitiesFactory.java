package com.disney.wdpro.opp.dine.di;

import android.app.Activity;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppEdgeActivityModule_ProvideOppActivitiesFactory implements tk0.e<Set<Class<? extends Activity>>> {

    private static final class InstanceHolder {
        static final OppEdgeActivityModule_ProvideOppActivitiesFactory INSTANCE = new OppEdgeActivityModule_ProvideOppActivitiesFactory();

        private InstanceHolder() {
        }
    }

    public static OppEdgeActivityModule_ProvideOppActivitiesFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<Class<? extends Activity>> provideOppActivities() {
        return (Set) tk0.i.e(OppEdgeActivityModule.provideOppActivities());
    }

    public Set<Class<? extends Activity>> get() {
        return provideOppActivities();
    }
}
