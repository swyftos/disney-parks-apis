package com.disney.wdpro.transportation.car_finder_ui.di;

import com.disney.wdpro.transportation.car_finder_ui.manual.ManualFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public abstract class CarFinderUIModule_ContributeManualFragment {

    public interface ManualFragmentSubcomponent extends b<ManualFragment> {

        public interface Factory extends b.a<ManualFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CarFinderUIModule_ContributeManualFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ManualFragmentSubcomponent.Factory factory);
}
