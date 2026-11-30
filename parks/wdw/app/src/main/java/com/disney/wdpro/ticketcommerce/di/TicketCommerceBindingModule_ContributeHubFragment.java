package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.fragments.HubFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule_ContributeHubFragment {

    public interface HubFragmentSubcomponent extends b<HubFragment> {

        public interface Factory extends b.a<HubFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketCommerceBindingModule_ContributeHubFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(HubFragmentSubcomponent.Factory factory);
}
