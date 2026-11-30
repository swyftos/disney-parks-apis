package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesPartyMixFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class TicketSalesBindingModule_ContributeTicketSalesPartyMixFragment {

    public interface TicketSalesPartyMixFragmentSubcomponent extends b<TicketSalesPartyMixFragment> {

        public interface Factory extends b.a<TicketSalesPartyMixFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesBindingModule_ContributeTicketSalesPartyMixFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TicketSalesPartyMixFragmentSubcomponent.Factory factory);
}
