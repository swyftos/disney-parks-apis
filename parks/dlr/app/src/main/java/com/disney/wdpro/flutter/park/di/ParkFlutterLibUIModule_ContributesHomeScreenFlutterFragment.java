package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.flutter.park.fragments.HomeScreenFlutterFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class ParkFlutterLibUIModule_ContributesHomeScreenFlutterFragment {

    public interface HomeScreenFlutterFragmentSubcomponent extends dagger.android.b<HomeScreenFlutterFragment> {

        public interface Factory extends dagger.android.b.a<HomeScreenFlutterFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ParkFlutterLibUIModule_ContributesHomeScreenFlutterFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(HomeScreenFlutterFragmentSubcomponent.Factory factory);
}
