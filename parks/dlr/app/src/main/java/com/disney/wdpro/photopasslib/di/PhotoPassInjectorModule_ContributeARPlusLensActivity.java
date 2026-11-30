package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributeARPlusLensActivity {

    public interface ARPlusLensActivitySubcomponent extends dagger.android.b<ARPlusLensActivity> {

        public interface Factory extends dagger.android.b.a<ARPlusLensActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributeARPlusLensActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ARPlusLensActivitySubcomponent.Factory factory);
}
