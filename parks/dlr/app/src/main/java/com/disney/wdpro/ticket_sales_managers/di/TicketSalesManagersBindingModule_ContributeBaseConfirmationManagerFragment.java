package com.disney.wdpro.ticket_sales_managers.di;

import com.disney.wdpro.ticket_sales_managers.fragments.BaseConfirmationManagerFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public abstract class TicketSalesManagersBindingModule_ContributeBaseConfirmationManagerFragment {

    public interface BaseConfirmationManagerFragmentSubcomponent extends b<BaseConfirmationManagerFragment> {

        public interface Factory extends b.a<BaseConfirmationManagerFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesManagersBindingModule_ContributeBaseConfirmationManagerFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(BaseConfirmationManagerFragmentSubcomponent.Factory factory);
}
