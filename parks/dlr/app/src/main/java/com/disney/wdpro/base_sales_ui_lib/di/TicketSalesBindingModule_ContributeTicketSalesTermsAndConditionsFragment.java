package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesTermsAndConditionsFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class TicketSalesBindingModule_ContributeTicketSalesTermsAndConditionsFragment {

    public interface TicketSalesTermsAndConditionsFragmentSubcomponent extends b<TicketSalesTermsAndConditionsFragment> {

        public interface Factory extends b.a<TicketSalesTermsAndConditionsFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesBindingModule_ContributeTicketSalesTermsAndConditionsFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TicketSalesTermsAndConditionsFragmentSubcomponent.Factory factory);
}
