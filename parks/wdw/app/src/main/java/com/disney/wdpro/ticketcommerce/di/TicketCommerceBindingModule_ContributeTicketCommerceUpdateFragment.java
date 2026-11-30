package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceUpdateFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule_ContributeTicketCommerceUpdateFragment {

    public interface TicketCommerceUpdateFragmentSubcomponent extends b<TicketCommerceUpdateFragment> {

        public interface Factory extends b.a<TicketCommerceUpdateFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketCommerceBindingModule_ContributeTicketCommerceUpdateFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TicketCommerceUpdateFragmentSubcomponent.Factory factory);
}
