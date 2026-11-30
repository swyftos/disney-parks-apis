package com.disney.wdpro.general_ticket_sales_ui.di;

import com.disney.wdpro.general_ticket_sales_ui.activities.GeneralTicketSalesActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public abstract class GeneralTicketSalesUIBindingModule_ContributeGeneralTicketSalesActivity {

    public interface GeneralTicketSalesActivitySubcomponent extends b<GeneralTicketSalesActivity> {

        public interface Factory extends b.a<GeneralTicketSalesActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private GeneralTicketSalesUIBindingModule_ContributeGeneralTicketSalesActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(GeneralTicketSalesActivitySubcomponent.Factory factory);
}
