package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesSpannableAboutFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class TicketSalesBindingModule_ContributeTicketSalesSpannableAboutFragment {

    public interface TicketSalesSpannableAboutFragmentSubcomponent extends b<TicketSalesSpannableAboutFragment> {

        public interface Factory extends b.a<TicketSalesSpannableAboutFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesBindingModule_ContributeTicketSalesSpannableAboutFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TicketSalesSpannableAboutFragmentSubcomponent.Factory factory);
}
