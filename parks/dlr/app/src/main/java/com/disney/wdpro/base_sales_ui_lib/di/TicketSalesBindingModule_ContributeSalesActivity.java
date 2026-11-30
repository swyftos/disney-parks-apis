package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class TicketSalesBindingModule_ContributeSalesActivity {

    public interface SalesActivitySubcomponent extends b<SalesActivity> {

        public interface Factory extends b.a<SalesActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketSalesBindingModule_ContributeSalesActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SalesActivitySubcomponent.Factory factory);
}
