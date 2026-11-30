package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsActivity;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OppDineAbstractModule_ContributesMobileOrderFinderDetailsActivity {

    public interface MobileOrderFinderDetailsActivitySubcomponent extends dagger.android.b<MobileOrderFinderDetailsActivity> {

        public interface Factory extends dagger.android.b.a<MobileOrderFinderDetailsActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OppDineAbstractModule_ContributesMobileOrderFinderDetailsActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MobileOrderFinderDetailsActivitySubcomponent.Factory factory);
}
