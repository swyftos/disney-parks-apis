package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.fragments.PartySelectFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule_ContributePartySelectFragment {

    public interface PartySelectFragmentSubcomponent extends b<PartySelectFragment> {

        public interface Factory extends b.a<PartySelectFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketCommerceBindingModule_ContributePartySelectFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(PartySelectFragmentSubcomponent.Factory factory);
}
