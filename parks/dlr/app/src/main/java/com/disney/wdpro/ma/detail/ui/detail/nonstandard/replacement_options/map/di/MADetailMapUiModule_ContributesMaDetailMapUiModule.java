package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.map.di;

import com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.map.MADetailMapFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public abstract class MADetailMapUiModule_ContributesMaDetailMapUiModule {

    public interface MADetailMapFragmentSubcomponent extends b<MADetailMapFragment> {

        public interface Factory extends b.a<MADetailMapFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private MADetailMapUiModule_ContributesMaDetailMapUiModule() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(MADetailMapFragmentSubcomponent.Factory factory);
}
