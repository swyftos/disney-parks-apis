package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.fragments.BlockoutCalendarFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule_ContributeBlockoutCalendarFragment {

    public interface BlockoutCalendarFragmentSubcomponent extends b<BlockoutCalendarFragment> {

        public interface Factory extends b.a<BlockoutCalendarFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketCommerceBindingModule_ContributeBlockoutCalendarFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(BlockoutCalendarFragmentSubcomponent.Factory factory);
}
