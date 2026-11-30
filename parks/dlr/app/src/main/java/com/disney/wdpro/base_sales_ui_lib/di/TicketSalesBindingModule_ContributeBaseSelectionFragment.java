package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class TicketSalesBindingModule_ContributeBaseSelectionFragment {

    public interface BaseSelectionFragmentSubcomponent extends b<BaseSelectionFragment> {

        public interface Factory extends b.a<BaseSelectionFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesBindingModule_ContributeBaseSelectionFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(BaseSelectionFragmentSubcomponent.Factory factory);
}
