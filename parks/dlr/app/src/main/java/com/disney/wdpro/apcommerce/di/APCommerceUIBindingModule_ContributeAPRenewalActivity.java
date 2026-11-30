package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.activities.APRenewalActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeAPRenewalActivity {

    public interface APRenewalActivitySubcomponent extends b<APRenewalActivity> {

        public interface Factory extends b.a<APRenewalActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeAPRenewalActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(APRenewalActivitySubcomponent.Factory factory);
}
