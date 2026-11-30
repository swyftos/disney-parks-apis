package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.fragments.TicketModsUpdateFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule_ContributeTicketModsUpdateFragment {

    public interface TicketModsUpdateFragmentSubcomponent extends b<TicketModsUpdateFragment> {

        public interface Factory extends b.a<TicketModsUpdateFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketCommerceBindingModule_ContributeTicketModsUpdateFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TicketModsUpdateFragmentSubcomponent.Factory factory);
}
