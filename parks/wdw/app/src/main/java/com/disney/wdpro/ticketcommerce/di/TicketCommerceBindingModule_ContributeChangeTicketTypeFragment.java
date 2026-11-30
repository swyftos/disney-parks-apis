package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.fragments.ChangeTicketTypeFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule_ContributeChangeTicketTypeFragment {

    public interface ChangeTicketTypeFragmentSubcomponent extends b<ChangeTicketTypeFragment> {

        public interface Factory extends b.a<ChangeTicketTypeFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketCommerceBindingModule_ContributeChangeTicketTypeFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ChangeTicketTypeFragmentSubcomponent.Factory factory);
}
