package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public abstract class TicketsAndPassesBindingModule_ContributeTicketsAndPassesViewFragment {

    public interface TicketsAndPassesViewFragmentSubcomponent extends dagger.android.b<TicketsAndPassesViewFragment> {

        public interface Factory extends dagger.android.b.a<TicketsAndPassesViewFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketsAndPassesBindingModule_ContributeTicketsAndPassesViewFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(TicketsAndPassesViewFragmentSubcomponent.Factory factory);
}
