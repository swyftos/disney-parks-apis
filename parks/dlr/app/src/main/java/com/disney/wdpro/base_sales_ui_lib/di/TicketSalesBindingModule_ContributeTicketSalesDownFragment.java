package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesDownFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class TicketSalesBindingModule_ContributeTicketSalesDownFragment {

    public interface TicketSalesDownFragmentSubcomponent extends b<TicketSalesDownFragment> {

        public interface Factory extends b.a<TicketSalesDownFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesBindingModule_ContributeTicketSalesDownFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TicketSalesDownFragmentSubcomponent.Factory factory);
}
