package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.flutter.park.fragments.FeatureMenuFragment;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class ParkFlutterLibUIModule_ContributesFeatureMenuFlutterFragment {

    public interface FeatureMenuFragmentSubcomponent extends cl0.b<FeatureMenuFragment> {

        public interface Factory extends cl0.b.a<FeatureMenuFragment> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ParkFlutterLibUIModule_ContributesFeatureMenuFlutterFragment() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(FeatureMenuFragmentSubcomponent.Factory factory);
}
