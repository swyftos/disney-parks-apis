package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.di;

import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.activities.TicketSalesHybridActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public abstract class TicketSalesHybridBindingModule_ContributeTicketSalesAndroidHybridActivity {

    public interface TicketSalesHybridActivitySubcomponent extends b<TicketSalesHybridActivity> {

        public interface Factory extends b.a<TicketSalesHybridActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesHybridBindingModule_ContributeTicketSalesAndroidHybridActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TicketSalesHybridActivitySubcomponent.Factory factory);
}
