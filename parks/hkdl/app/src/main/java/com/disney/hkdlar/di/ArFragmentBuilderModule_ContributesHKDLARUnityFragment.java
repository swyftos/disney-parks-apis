package com.disney.hkdlar.di;

import cl0.b;
import com.disney.hkdlar.activities.HKDLARUnityFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class ArFragmentBuilderModule_ContributesHKDLARUnityFragment {

    public interface HKDLARUnityFragmentSubcomponent extends b<HKDLARUnityFragment> {

        public interface Factory extends b.a<HKDLARUnityFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ArFragmentBuilderModule_ContributesHKDLARUnityFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(HKDLARUnityFragmentSubcomponent.Factory factory);
}
