package com.disney.wdpro.my_plans_ui.di;

import com.disney.wdpro.my_plans_ui.ui.fragment.MyPlansEECDetailScreenFragment;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public abstract class MyPlansAbstractUiModule_ContributesMyPlansEECDetailScreenFragment {

    public interface MyPlansEECDetailScreenFragmentSubcomponent extends dagger.android.b<MyPlansEECDetailScreenFragment> {

        public interface Factory extends dagger.android.b.a<MyPlansEECDetailScreenFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private MyPlansAbstractUiModule_ContributesMyPlansEECDetailScreenFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MyPlansEECDetailScreenFragmentSubcomponent.Factory factory);
}
