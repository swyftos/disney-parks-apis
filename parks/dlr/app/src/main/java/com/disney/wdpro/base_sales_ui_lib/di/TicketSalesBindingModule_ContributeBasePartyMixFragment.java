package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.fragments.BasePartyMixFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class TicketSalesBindingModule_ContributeBasePartyMixFragment {

    public interface BasePartyMixFragmentSubcomponent extends b<BasePartyMixFragment> {

        public interface Factory extends b.a<BasePartyMixFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesBindingModule_ContributeBasePartyMixFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(BasePartyMixFragmentSubcomponent.Factory factory);
}
