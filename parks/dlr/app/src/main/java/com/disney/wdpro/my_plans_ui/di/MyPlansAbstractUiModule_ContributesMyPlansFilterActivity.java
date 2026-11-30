package com.disney.wdpro.my_plans_ui.di;

import com.disney.wdpro.my_plans_ui.ui.activity.MyPlansFilterActivity;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public abstract class MyPlansAbstractUiModule_ContributesMyPlansFilterActivity {

    public interface MyPlansFilterActivitySubcomponent extends dagger.android.b<MyPlansFilterActivity> {

        public interface Factory extends dagger.android.b.a<MyPlansFilterActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private MyPlansAbstractUiModule_ContributesMyPlansFilterActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MyPlansFilterActivitySubcomponent.Factory factory);
}
