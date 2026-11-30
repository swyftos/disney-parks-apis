package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.flutter.park.fragments.FeatureMenuFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class ParkFlutterLibUIModule_ContributesFeatureMenuFlutterFragment {

    public interface FeatureMenuFragmentSubcomponent extends dagger.android.b<FeatureMenuFragment> {

        public interface Factory extends dagger.android.b.a<FeatureMenuFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ParkFlutterLibUIModule_ContributesFeatureMenuFlutterFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(FeatureMenuFragmentSubcomponent.Factory factory);
}
