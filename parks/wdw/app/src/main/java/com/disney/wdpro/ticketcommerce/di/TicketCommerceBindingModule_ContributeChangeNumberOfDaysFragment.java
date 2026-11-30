package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.fragments.ChangeNumberOfDaysFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule_ContributeChangeNumberOfDaysFragment {

    public interface ChangeNumberOfDaysFragmentSubcomponent extends b<ChangeNumberOfDaysFragment> {

        public interface Factory extends b.a<ChangeNumberOfDaysFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketCommerceBindingModule_ContributeChangeNumberOfDaysFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ChangeNumberOfDaysFragmentSubcomponent.Factory factory);
}
