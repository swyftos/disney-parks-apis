package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesAboutFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class TicketSalesBindingModule_ContributeTicketSalesAboutFragment {

    public interface TicketSalesAboutFragmentSubcomponent extends b<TicketSalesAboutFragment> {

        public interface Factory extends b.a<TicketSalesAboutFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesBindingModule_ContributeTicketSalesAboutFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TicketSalesAboutFragmentSubcomponent.Factory factory);
}
