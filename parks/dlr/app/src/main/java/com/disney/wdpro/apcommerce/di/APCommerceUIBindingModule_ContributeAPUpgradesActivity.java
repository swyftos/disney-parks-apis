package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.activities.APUpgradesActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeAPUpgradesActivity {

    public interface APUpgradesActivitySubcomponent extends b<APUpgradesActivity> {

        public interface Factory extends b.a<APUpgradesActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeAPUpgradesActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(APUpgradesActivitySubcomponent.Factory factory);
}
