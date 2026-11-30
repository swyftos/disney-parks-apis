package com.disney.wdpro.transportation.car_finder_ui.di;

import com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderHubFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public abstract class CarFinderUIModule_ContributeCarFinderHubFragment {

    public interface CarFinderHubFragmentSubcomponent extends b<CarFinderHubFragment> {

        public interface Factory extends b.a<CarFinderHubFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CarFinderUIModule_ContributeCarFinderHubFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(CarFinderHubFragmentSubcomponent.Factory factory);
}
