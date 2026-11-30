package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.ticketsandpasses.ui.activities.TicketsAndPassesReassignActivity;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketsAndPassesBindingModule_ContributeTicketsAndPassesReassignActivity {

    public interface TicketsAndPassesReassignActivitySubcomponent extends dagger.android.b<TicketsAndPassesReassignActivity> {

        public interface Factory extends dagger.android.b.a<TicketsAndPassesReassignActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketsAndPassesBindingModule_ContributeTicketsAndPassesReassignActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(TicketsAndPassesReassignActivitySubcomponent.Factory factory);
}
