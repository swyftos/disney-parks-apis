package com.disney.wdpro.ticket_sales_managers.di;

import com.disney.wdpro.ticket_sales_managers.fragments.BaseSelectionVASFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public abstract class TicketSalesManagersBindingModule_ContributeBaseSelectionVASFragment {

    public interface BaseSelectionVASFragmentSubcomponent extends b<BaseSelectionVASFragment> {

        public interface Factory extends b.a<BaseSelectionVASFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesManagersBindingModule_ContributeBaseSelectionVASFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(BaseSelectionVASFragmentSubcomponent.Factory factory);
}
