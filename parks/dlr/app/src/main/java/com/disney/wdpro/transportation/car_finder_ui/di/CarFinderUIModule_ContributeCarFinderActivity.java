package com.disney.wdpro.transportation.car_finder_ui.di;

import com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public abstract class CarFinderUIModule_ContributeCarFinderActivity {

    public interface CarFinderActivitySubcomponent extends b<CarFinderActivity> {

        public interface Factory extends b.a<CarFinderActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CarFinderUIModule_ContributeCarFinderActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(CarFinderActivitySubcomponent.Factory factory);
}
