package com.disney.wdpro.general_ticket_sales_ui.di;

import com.disney.wdpro.general_ticket_sales_ui.activities.TicketSalesHybridActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public abstract class GeneralTicketSalesUIBindingModule_ContributeTicketSalesHybridActivity {

    public interface TicketSalesHybridActivitySubcomponent extends b<TicketSalesHybridActivity> {

        public interface Factory extends b.a<TicketSalesHybridActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private GeneralTicketSalesUIBindingModule_ContributeTicketSalesHybridActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TicketSalesHybridActivitySubcomponent.Factory factory);
}
