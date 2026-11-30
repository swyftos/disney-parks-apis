package com.disney.wdpro.general_ticket_sales_ui.di;

import com.disney.wdpro.general_ticket_sales_ui.fragment.MaxPassSalesDownFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public abstract class GeneralTicketSalesUIBindingModule_ContributeMaxPassSalesDownFragment {

    public interface MaxPassSalesDownFragmentSubcomponent extends b<MaxPassSalesDownFragment> {

        public interface Factory extends b.a<MaxPassSalesDownFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private GeneralTicketSalesUIBindingModule_ContributeMaxPassSalesDownFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(MaxPassSalesDownFragmentSubcomponent.Factory factory);
}
