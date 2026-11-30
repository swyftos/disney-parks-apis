package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.ARPlusExploreLensActivity;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributeARPlusExploreLensActivity {

    public interface ARPlusExploreLensActivitySubcomponent extends dagger.android.b<ARPlusExploreLensActivity> {

        public interface Factory extends dagger.android.b.a<ARPlusExploreLensActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributeARPlusExploreLensActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ARPlusExploreLensActivitySubcomponent.Factory factory);
}
