package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.ticketsandpasses.flutter.ui.TicketsAndPassesFlutterFragment;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public abstract class TicketsAndPassesBindingModule_ContributeTicketsAndPassesFlutterFragment {

    public interface TicketsAndPassesFlutterFragmentSubcomponent extends dagger.android.b<TicketsAndPassesFlutterFragment> {

        public interface Factory extends dagger.android.b.a<TicketsAndPassesFlutterFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketsAndPassesBindingModule_ContributeTicketsAndPassesFlutterFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(TicketsAndPassesFlutterFragmentSubcomponent.Factory factory);
}
