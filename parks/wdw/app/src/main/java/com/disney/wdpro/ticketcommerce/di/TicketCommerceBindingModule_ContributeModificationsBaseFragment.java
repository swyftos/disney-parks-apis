package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.fragments.ModificationsBaseFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule_ContributeModificationsBaseFragment {

    public interface ModificationsBaseFragmentSubcomponent extends b<ModificationsBaseFragment> {

        public interface Factory extends b.a<ModificationsBaseFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketCommerceBindingModule_ContributeModificationsBaseFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ModificationsBaseFragmentSubcomponent.Factory factory);
}
