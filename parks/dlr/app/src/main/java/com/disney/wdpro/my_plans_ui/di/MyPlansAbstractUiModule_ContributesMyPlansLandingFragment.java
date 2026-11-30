package com.disney.wdpro.my_plans_ui.di;

import com.disney.wdpro.my_plans_ui.ui.fragment.MyPlansLandingFragment;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public abstract class MyPlansAbstractUiModule_ContributesMyPlansLandingFragment {

    public interface MyPlansLandingFragmentSubcomponent extends dagger.android.b<MyPlansLandingFragment> {

        public interface Factory extends dagger.android.b.a<MyPlansLandingFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private MyPlansAbstractUiModule_ContributesMyPlansLandingFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MyPlansLandingFragmentSubcomponent.Factory factory);
}
