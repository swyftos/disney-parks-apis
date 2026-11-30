package com.disney.hkdlprofile.di;

import cl0.b;
import com.disney.hkdlprofile.webview.HKDLProfileWebServices;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class ProfileActivityBuilderModule_ContributesHKDLProfileWebServices {

    public interface HKDLProfileWebServicesSubcomponent extends b<HKDLProfileWebServices> {

        public interface Factory extends b.a<HKDLProfileWebServices> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileActivityBuilderModule_ContributesHKDLProfileWebServices() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(HKDLProfileWebServicesSubcomponent.Factory factory);
}
