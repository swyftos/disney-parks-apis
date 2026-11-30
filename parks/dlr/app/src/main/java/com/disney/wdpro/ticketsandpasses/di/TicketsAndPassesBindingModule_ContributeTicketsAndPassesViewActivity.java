package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.ticketsandpasses.ui.activities.TicketsAndPassesViewActivity;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public abstract class TicketsAndPassesBindingModule_ContributeTicketsAndPassesViewActivity {

    public interface TicketsAndPassesViewActivitySubcomponent extends dagger.android.b<TicketsAndPassesViewActivity> {

        public interface Factory extends dagger.android.b.a<TicketsAndPassesViewActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketsAndPassesBindingModule_ContributeTicketsAndPassesViewActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(TicketsAndPassesViewActivitySubcomponent.Factory factory);
}
