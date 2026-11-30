package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.fragments.TicketSalesDownFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule_ContributeTicketSalesDownFragment {

    public interface TicketSalesDownFragmentSubcomponent extends b<TicketSalesDownFragment> {

        public interface Factory extends b.a<TicketSalesDownFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketCommerceBindingModule_ContributeTicketSalesDownFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TicketSalesDownFragmentSubcomponent.Factory factory);
}
