package com.disney.wdpro.my_plans_ui.di;

import android.app.Activity;
import java.util.Set;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class MyPlansEdgeActivityModule_ProvideMyPlansActivitiesFactory implements tk0.e<Set<Class<? extends Activity>>> {

    private static final class InstanceHolder {
        static final MyPlansEdgeActivityModule_ProvideMyPlansActivitiesFactory INSTANCE = new MyPlansEdgeActivityModule_ProvideMyPlansActivitiesFactory();

        private InstanceHolder() {
        }
    }

    public static MyPlansEdgeActivityModule_ProvideMyPlansActivitiesFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<Class<? extends Activity>> provideMyPlansActivities() {
        return (Set) i.e(MyPlansEdgeActivityModule.provideMyPlansActivities());
    }

    public Set<Class<? extends Activity>> get() {
        return provideMyPlansActivities();
    }
}
