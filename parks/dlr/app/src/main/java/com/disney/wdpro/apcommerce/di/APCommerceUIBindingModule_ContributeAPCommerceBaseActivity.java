package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.activities.base.APCommerceBaseActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeAPCommerceBaseActivity {

    public interface APCommerceBaseActivitySubcomponent extends b<APCommerceBaseActivity> {

        public interface Factory extends b.a<APCommerceBaseActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeAPCommerceBaseActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(APCommerceBaseActivitySubcomponent.Factory factory);
}
