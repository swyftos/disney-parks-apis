package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.passport.flutter.ui.PassportFlutterActivity;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public abstract class TicketsAndPassesBindingModule_ContributePassportFlutterActivity {

    public interface PassportFlutterActivitySubcomponent extends dagger.android.b<PassportFlutterActivity> {

        public interface Factory extends dagger.android.b.a<PassportFlutterActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketsAndPassesBindingModule_ContributePassportFlutterActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(PassportFlutterActivitySubcomponent.Factory factory);
}
