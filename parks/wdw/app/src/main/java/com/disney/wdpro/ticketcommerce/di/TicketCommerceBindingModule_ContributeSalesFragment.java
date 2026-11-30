package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule_ContributeSalesFragment {

    public interface SalesFragmentSubcomponent extends b<SalesFragment> {

        public interface Factory extends b.a<SalesFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketCommerceBindingModule_ContributeSalesFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SalesFragmentSubcomponent.Factory factory);
}
