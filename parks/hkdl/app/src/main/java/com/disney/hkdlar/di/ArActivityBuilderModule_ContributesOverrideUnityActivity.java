package com.disney.hkdlar.di;

import cl0.b;
import rh.a;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class ArActivityBuilderModule_ContributesOverrideUnityActivity {

    public interface OverrideUnityActivitySubcomponent extends b<a> {

        public interface Factory extends b.a<a> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ArActivityBuilderModule_ContributesOverrideUnityActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(OverrideUnityActivitySubcomponent.Factory factory);
}
