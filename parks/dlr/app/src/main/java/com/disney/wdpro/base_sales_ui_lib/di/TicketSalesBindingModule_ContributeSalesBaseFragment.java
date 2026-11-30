package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class TicketSalesBindingModule_ContributeSalesBaseFragment {

    public interface SalesBaseFragmentSubcomponent extends b<SalesBaseFragment> {

        public interface Factory extends b.a<SalesBaseFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesBindingModule_ContributeSalesBaseFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SalesBaseFragmentSubcomponent.Factory factory);
}
