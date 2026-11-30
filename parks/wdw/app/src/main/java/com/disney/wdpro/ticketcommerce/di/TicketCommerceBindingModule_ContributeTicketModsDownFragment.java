package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.fragments.TicketModsDownFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule_ContributeTicketModsDownFragment {

    public interface TicketModsDownFragmentSubcomponent extends b<TicketModsDownFragment> {

        public interface Factory extends b.a<TicketModsDownFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketCommerceBindingModule_ContributeTicketModsDownFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TicketModsDownFragmentSubcomponent.Factory factory);
}
