package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.mvvm.router.presentation.MobileOrderRouterActivity;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OppDineAbstractModule_ContributesMobileOrderRouterActivity {

    public interface MobileOrderRouterActivitySubcomponent extends dagger.android.b<MobileOrderRouterActivity> {

        public interface Factory extends dagger.android.b.a<MobileOrderRouterActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OppDineAbstractModule_ContributesMobileOrderRouterActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MobileOrderRouterActivitySubcomponent.Factory factory);
}
