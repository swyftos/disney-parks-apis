package com.disney.wdpro.my_plans_ui.di;

import com.disney.wdpro.my_plans_ui.ui.activity.MyPlansDetailsScreenActivity;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public abstract class MyPlansAbstractUiModule_ContributesMyPlansDetailsScreenActivity {

    public interface MyPlansDetailsScreenActivitySubcomponent extends dagger.android.b<MyPlansDetailsScreenActivity> {

        public interface Factory extends dagger.android.b.a<MyPlansDetailsScreenActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private MyPlansAbstractUiModule_ContributesMyPlansDetailsScreenActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MyPlansDetailsScreenActivitySubcomponent.Factory factory);
}
