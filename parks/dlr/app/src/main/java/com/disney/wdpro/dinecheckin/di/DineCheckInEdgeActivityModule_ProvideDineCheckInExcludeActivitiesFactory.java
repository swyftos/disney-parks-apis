package com.disney.wdpro.dinecheckin.di;

import android.app.Activity;
import java.util.Set;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInEdgeActivityModule_ProvideDineCheckInExcludeActivitiesFactory implements tk0.e<Set<Class<? extends Activity>>> {

    private static final class InstanceHolder {
        static final DineCheckInEdgeActivityModule_ProvideDineCheckInExcludeActivitiesFactory INSTANCE = new DineCheckInEdgeActivityModule_ProvideDineCheckInExcludeActivitiesFactory();

        private InstanceHolder() {
        }
    }

    public static DineCheckInEdgeActivityModule_ProvideDineCheckInExcludeActivitiesFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<Class<? extends Activity>> provideDineCheckInExcludeActivities() {
        return (Set) i.e(DineCheckInEdgeActivityModule.provideDineCheckInExcludeActivities());
    }

    public Set<Class<? extends Activity>> get() {
        return provideDineCheckInExcludeActivities();
    }
}
