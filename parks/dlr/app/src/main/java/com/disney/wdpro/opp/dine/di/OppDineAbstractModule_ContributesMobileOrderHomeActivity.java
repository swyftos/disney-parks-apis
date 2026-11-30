package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderHomeActivity;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OppDineAbstractModule_ContributesMobileOrderHomeActivity {

    public interface MobileOrderHomeActivitySubcomponent extends dagger.android.b<MobileOrderHomeActivity> {

        public interface Factory extends dagger.android.b.a<MobileOrderHomeActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OppDineAbstractModule_ContributesMobileOrderHomeActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MobileOrderHomeActivitySubcomponent.Factory factory);
}
