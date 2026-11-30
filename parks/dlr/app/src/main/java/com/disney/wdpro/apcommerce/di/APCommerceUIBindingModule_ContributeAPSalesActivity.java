package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.activities.APSalesActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeAPSalesActivity {

    public interface APSalesActivitySubcomponent extends b<APSalesActivity> {

        public interface Factory extends b.a<APSalesActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeAPSalesActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(APSalesActivitySubcomponent.Factory factory);
}
