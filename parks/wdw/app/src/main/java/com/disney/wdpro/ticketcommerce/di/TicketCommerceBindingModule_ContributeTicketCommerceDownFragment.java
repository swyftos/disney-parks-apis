package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceDownFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule_ContributeTicketCommerceDownFragment {

    public interface TicketCommerceDownFragmentSubcomponent extends b<TicketCommerceDownFragment> {

        public interface Factory extends b.a<TicketCommerceDownFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketCommerceBindingModule_ContributeTicketCommerceDownFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TicketCommerceDownFragmentSubcomponent.Factory factory);
}
