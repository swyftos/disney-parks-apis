package com.disney.wdpro.my_plans_ui.di;

import com.disney.wdpro.my_plans_ui.ui.fragment.MyPlansFilterFragment;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public abstract class MyPlansAbstractUiModule_ContributesMyPlansFilterFragment {

    public interface MyPlansFilterFragmentSubcomponent extends dagger.android.b<MyPlansFilterFragment> {

        public interface Factory extends dagger.android.b.a<MyPlansFilterFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private MyPlansAbstractUiModule_ContributesMyPlansFilterFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MyPlansFilterFragmentSubcomponent.Factory factory);
}
