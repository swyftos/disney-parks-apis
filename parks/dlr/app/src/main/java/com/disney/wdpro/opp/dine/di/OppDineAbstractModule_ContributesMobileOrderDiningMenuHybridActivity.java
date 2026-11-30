package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.mvvm.web_dining_menu.presentation.MobileOrderDiningMenuHybridActivity;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OppDineAbstractModule_ContributesMobileOrderDiningMenuHybridActivity {

    public interface MobileOrderDiningMenuHybridActivitySubcomponent extends dagger.android.b<MobileOrderDiningMenuHybridActivity> {

        public interface Factory extends dagger.android.b.a<MobileOrderDiningMenuHybridActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OppDineAbstractModule_ContributesMobileOrderDiningMenuHybridActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MobileOrderDiningMenuHybridActivitySubcomponent.Factory factory);
}
