package com.disney.wdpro.ticket_sales_managers.di;

import com.disney.wdpro.ticket_sales_managers.fragments.PartyFilterFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public abstract class TicketSalesManagersBindingModule_ContributePartyFilterFragment {

    public interface PartyFilterFragmentSubcomponent extends b<PartyFilterFragment> {

        public interface Factory extends b.a<PartyFilterFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesManagersBindingModule_ContributePartyFilterFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(PartyFilterFragmentSubcomponent.Factory factory);
}
