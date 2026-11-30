package com.disney.wdpro.general_ticket_sales_ui.di;

import com.disney.wdpro.general_ticket_sales_ui.activities.WDWTicketSalesActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public abstract class GeneralTicketSalesUIBindingModule_ContributeWDWTicketSalesActivity {

    public interface WDWTicketSalesActivitySubcomponent extends b<WDWTicketSalesActivity> {

        public interface Factory extends b.a<WDWTicketSalesActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private GeneralTicketSalesUIBindingModule_ContributeWDWTicketSalesActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(WDWTicketSalesActivitySubcomponent.Factory factory);
}
