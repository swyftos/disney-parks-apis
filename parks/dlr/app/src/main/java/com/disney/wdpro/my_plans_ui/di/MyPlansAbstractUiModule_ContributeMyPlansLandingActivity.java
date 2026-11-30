package com.disney.wdpro.my_plans_ui.di;

import com.disney.wdpro.my_plans_ui.ui.activity.MyPlansLandingActivity;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public abstract class MyPlansAbstractUiModule_ContributeMyPlansLandingActivity {

    public interface MyPlansLandingActivitySubcomponent extends dagger.android.b<MyPlansLandingActivity> {

        public interface Factory extends dagger.android.b.a<MyPlansLandingActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private MyPlansAbstractUiModule_ContributeMyPlansLandingActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MyPlansLandingActivitySubcomponent.Factory factory);
}
