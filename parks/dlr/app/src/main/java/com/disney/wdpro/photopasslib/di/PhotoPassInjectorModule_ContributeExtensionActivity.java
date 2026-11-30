package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributeExtensionActivity {

    public interface ExtensionActivitySubcomponent extends dagger.android.b<ExtensionActivity> {

        public interface Factory extends dagger.android.b.a<ExtensionActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributeExtensionActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ExtensionActivitySubcomponent.Factory factory);
}
