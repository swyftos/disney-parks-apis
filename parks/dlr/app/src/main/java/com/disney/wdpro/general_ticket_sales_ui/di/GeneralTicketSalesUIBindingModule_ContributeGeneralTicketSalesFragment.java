package com.disney.wdpro.general_ticket_sales_ui.di;

import com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public abstract class GeneralTicketSalesUIBindingModule_ContributeGeneralTicketSalesFragment {

    public interface GeneralTicketSalesFragmentSubcomponent extends b<GeneralTicketSalesFragment> {

        public interface Factory extends b.a<GeneralTicketSalesFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private GeneralTicketSalesUIBindingModule_ContributeGeneralTicketSalesFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(GeneralTicketSalesFragmentSubcomponent.Factory factory);
}
