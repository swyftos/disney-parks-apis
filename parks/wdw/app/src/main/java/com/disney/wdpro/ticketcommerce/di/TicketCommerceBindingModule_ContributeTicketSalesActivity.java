package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.activities.TicketSalesActivity;
import dagger.android.b;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule_ContributeTicketSalesActivity {

    public interface TicketSalesActivitySubcomponent extends b<TicketSalesActivity> {

        public interface Factory extends b.a<TicketSalesActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketCommerceBindingModule_ContributeTicketSalesActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TicketSalesActivitySubcomponent.Factory factory);
}
