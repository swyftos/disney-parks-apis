package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.activities.TicketSalesActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class TicketSalesBindingModule_ContributeTicketSalesActivity {

    public interface TicketSalesActivitySubcomponent extends b<TicketSalesActivity> {

        public interface Factory extends b.a<TicketSalesActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesBindingModule_ContributeTicketSalesActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TicketSalesActivitySubcomponent.Factory factory);
}
