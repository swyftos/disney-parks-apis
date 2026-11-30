package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.fragments.BaseConfirmationFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class TicketSalesBindingModule_ContributeBaseConfirmationFragment {

    public interface BaseConfirmationFragmentSubcomponent extends b<BaseConfirmationFragment> {

        public interface Factory extends b.a<BaseConfirmationFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesBindingModule_ContributeBaseConfirmationFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(BaseConfirmationFragmentSubcomponent.Factory factory);
}
