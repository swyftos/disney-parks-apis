package com.disney.hkdlar.di;

import cl0.b;
import com.disney.hkdlar.activities.HKDLARLoadingFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class ArFragmentBuilderModule_ContributesHKDLLARLoadingFragment {

    public interface HKDLARLoadingFragmentSubcomponent extends b<HKDLARLoadingFragment> {

        public interface Factory extends b.a<HKDLARLoadingFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ArFragmentBuilderModule_ContributesHKDLLARLoadingFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(HKDLARLoadingFragmentSubcomponent.Factory factory);
}
