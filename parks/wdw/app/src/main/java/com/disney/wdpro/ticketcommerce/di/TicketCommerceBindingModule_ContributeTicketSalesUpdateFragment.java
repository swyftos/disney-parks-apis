package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.fragments.TicketSalesUpdateFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule_ContributeTicketSalesUpdateFragment {

    public interface TicketSalesUpdateFragmentSubcomponent extends b<TicketSalesUpdateFragment> {

        public interface Factory extends b.a<TicketSalesUpdateFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketCommerceBindingModule_ContributeTicketSalesUpdateFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TicketSalesUpdateFragmentSubcomponent.Factory factory);
}
