package com.disney.wdpro.ticketsandpasses.di;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public abstract class TicketsAndPassesBindingModule_ContributePassportFlutterFragment {

    public interface PassportFlutterFragmentSubcomponent extends dagger.android.b<com.disney.wdpro.passport.flutter.ui.e> {

        public interface Factory extends dagger.android.b.a<com.disney.wdpro.passport.flutter.ui.e> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private TicketsAndPassesBindingModule_ContributePassportFlutterFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(PassportFlutterFragmentSubcomponent.Factory factory);
}
