package com.disney.hkdlar.di;

import cl0.b;
import com.disney.hkdlar.activities.HKDLARUnityActivity;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class ArActivityBuilderModule_ContributesHKDLARUnityActivity {

    public interface HKDLARUnityActivitySubcomponent extends b<HKDLARUnityActivity> {

        public interface Factory extends b.a<HKDLARUnityActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ArActivityBuilderModule_ContributesHKDLARUnityActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(HKDLARUnityActivitySubcomponent.Factory factory);
}
