package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ezprint.ui.EzPrintActivity;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributeEzPrintActivity {

    public interface EzPrintActivitySubcomponent extends dagger.android.b<EzPrintActivity> {

        public interface Factory extends dagger.android.b.a<EzPrintActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributeEzPrintActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(EzPrintActivitySubcomponent.Factory factory);
}
