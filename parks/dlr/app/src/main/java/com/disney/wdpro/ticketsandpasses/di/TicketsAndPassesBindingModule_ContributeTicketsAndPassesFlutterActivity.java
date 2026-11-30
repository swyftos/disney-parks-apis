package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.ticketsandpasses.flutter.ui.TicketsAndPassesFlutterActivity;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public abstract class TicketsAndPassesBindingModule_ContributeTicketsAndPassesFlutterActivity {

    public interface TicketsAndPassesFlutterActivitySubcomponent extends dagger.android.b<TicketsAndPassesFlutterActivity> {

        public interface Factory extends dagger.android.b.a<TicketsAndPassesFlutterActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketsAndPassesBindingModule_ContributeTicketsAndPassesFlutterActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(TicketsAndPassesFlutterActivitySubcomponent.Factory factory);
}
