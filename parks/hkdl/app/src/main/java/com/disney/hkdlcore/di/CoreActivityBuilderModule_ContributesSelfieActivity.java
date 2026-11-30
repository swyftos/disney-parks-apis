package com.disney.hkdlcore.di;

import cl0.b;
import com.disney.hkdlcore.views.selfie.SelfieActivity;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CoreActivityBuilderModule_ContributesSelfieActivity {

    public interface SelfieActivitySubcomponent extends b<SelfieActivity> {

        public interface Factory extends b.a<SelfieActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CoreActivityBuilderModule_ContributesSelfieActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SelfieActivitySubcomponent.Factory factory);
}
