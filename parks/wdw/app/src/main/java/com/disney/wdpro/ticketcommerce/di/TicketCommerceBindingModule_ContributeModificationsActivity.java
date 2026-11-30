package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.activities.ModificationsActivity;
import dagger.android.b;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceBindingModule_ContributeModificationsActivity {

    public interface ModificationsActivitySubcomponent extends b<ModificationsActivity> {

        public interface Factory extends b.a<ModificationsActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketCommerceBindingModule_ContributeModificationsActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ModificationsActivitySubcomponent.Factory factory);
}
