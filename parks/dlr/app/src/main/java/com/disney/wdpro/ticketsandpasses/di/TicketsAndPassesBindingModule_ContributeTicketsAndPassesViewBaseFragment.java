package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewBaseFragment;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public abstract class TicketsAndPassesBindingModule_ContributeTicketsAndPassesViewBaseFragment {

    public interface TicketsAndPassesViewBaseFragmentSubcomponent extends dagger.android.b<TicketsAndPassesViewBaseFragment> {

        public interface Factory extends dagger.android.b.a<TicketsAndPassesViewBaseFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketsAndPassesBindingModule_ContributeTicketsAndPassesViewBaseFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(TicketsAndPassesViewBaseFragmentSubcomponent.Factory factory);
}
