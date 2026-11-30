package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.map.di;

import cl0.b;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.map.MADetailMapFragment;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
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
