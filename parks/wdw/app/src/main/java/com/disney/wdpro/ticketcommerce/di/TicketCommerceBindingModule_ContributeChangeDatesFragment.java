package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.fragments.ChangeDatesFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule_ContributeChangeDatesFragment {

    public interface ChangeDatesFragmentSubcomponent extends b<ChangeDatesFragment> {

        public interface Factory extends b.a<ChangeDatesFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketCommerceBindingModule_ContributeChangeDatesFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ChangeDatesFragmentSubcomponent.Factory factory);
}
