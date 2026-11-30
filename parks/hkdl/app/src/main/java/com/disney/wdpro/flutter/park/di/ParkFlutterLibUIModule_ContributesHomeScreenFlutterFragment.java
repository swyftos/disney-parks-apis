package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.flutter.park.fragments.HomeScreenFlutterFragment;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class ParkFlutterLibUIModule_ContributesHomeScreenFlutterFragment {

    public interface HomeScreenFlutterFragmentSubcomponent extends cl0.b<HomeScreenFlutterFragment> {

        public interface Factory extends cl0.b.a<HomeScreenFlutterFragment> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ParkFlutterLibUIModule_ContributesHomeScreenFlutterFragment() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(HomeScreenFlutterFragmentSubcomponent.Factory factory);
}
