package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.fragments.InformationFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule_ContributeInformationFragment {

    public interface InformationFragmentSubcomponent extends b<InformationFragment> {

        public interface Factory extends b.a<InformationFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketCommerceBindingModule_ContributeInformationFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(InformationFragmentSubcomponent.Factory factory);
}
