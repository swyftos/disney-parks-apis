package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.activities.SalesBaseActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class TicketSalesBindingModule_ContributeSalesBaseActivity {

    public interface SalesBaseActivitySubcomponent extends b<SalesBaseActivity> {

        public interface Factory extends b.a<SalesBaseActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesBindingModule_ContributeSalesBaseActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SalesBaseActivitySubcomponent.Factory factory);
}
