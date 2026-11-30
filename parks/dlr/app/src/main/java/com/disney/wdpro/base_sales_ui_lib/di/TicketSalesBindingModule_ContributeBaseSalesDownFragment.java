package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.fragments.BaseSalesDownFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class TicketSalesBindingModule_ContributeBaseSalesDownFragment {

    public interface BaseSalesDownFragmentSubcomponent extends b<BaseSalesDownFragment> {

        public interface Factory extends b.a<BaseSalesDownFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesBindingModule_ContributeBaseSalesDownFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(BaseSalesDownFragmentSubcomponent.Factory factory);
}
