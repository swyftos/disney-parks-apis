package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule_ContributeTicketCommerceBaseFragment {

    public interface TicketCommerceBaseFragmentSubcomponent extends b<TicketCommerceBaseFragment> {

        public interface Factory extends b.a<TicketCommerceBaseFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketCommerceBindingModule_ContributeTicketCommerceBaseFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TicketCommerceBaseFragmentSubcomponent.Factory factory);
}
