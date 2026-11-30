package com.disney.wdpro.dinecheckin.di;

import android.app.Activity;
import java.util.Set;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInEdgeActivityModule_ProvideDineCheckInActivitiesFactory implements tk0.e<Set<Class<? extends Activity>>> {

    private static final class InstanceHolder {
        static final DineCheckInEdgeActivityModule_ProvideDineCheckInActivitiesFactory INSTANCE = new DineCheckInEdgeActivityModule_ProvideDineCheckInActivitiesFactory();

        private InstanceHolder() {
        }
    }

    public static DineCheckInEdgeActivityModule_ProvideDineCheckInActivitiesFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<Class<? extends Activity>> provideDineCheckInActivities() {
        return (Set) i.e(DineCheckInEdgeActivityModule.provideDineCheckInActivities());
    }

    public Set<Class<? extends Activity>> get() {
        return provideDineCheckInActivities();
    }
}
