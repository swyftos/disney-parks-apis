package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensPreviewActivity;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributeARPlusLensPreviewActivity {

    public interface ARPlusLensPreviewActivitySubcomponent extends dagger.android.b<ARPlusLensPreviewActivity> {

        public interface Factory extends dagger.android.b.a<ARPlusLensPreviewActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributeARPlusLensPreviewActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ARPlusLensPreviewActivitySubcomponent.Factory factory);
}
