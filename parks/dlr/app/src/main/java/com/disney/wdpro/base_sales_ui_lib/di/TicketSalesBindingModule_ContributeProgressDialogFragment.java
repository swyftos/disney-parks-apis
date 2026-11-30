package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.fragments.ProgressDialogFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class TicketSalesBindingModule_ContributeProgressDialogFragment {

    public interface ProgressDialogFragmentSubcomponent extends b<ProgressDialogFragment> {

        public interface Factory extends b.a<ProgressDialogFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesBindingModule_ContributeProgressDialogFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ProgressDialogFragmentSubcomponent.Factory factory);
}
