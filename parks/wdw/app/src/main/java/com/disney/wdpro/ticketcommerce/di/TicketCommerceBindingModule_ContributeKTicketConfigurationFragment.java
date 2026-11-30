package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.fragments.KTicketConfigurationFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule_ContributeKTicketConfigurationFragment {

    public interface KTicketConfigurationFragmentSubcomponent extends b<KTicketConfigurationFragment> {

        public interface Factory extends b.a<KTicketConfigurationFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketCommerceBindingModule_ContributeKTicketConfigurationFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(KTicketConfigurationFragmentSubcomponent.Factory factory);
}
