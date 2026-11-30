package com.disney.hkdlar.di;

import cl0.b;
import com.disney.hkdlar.activities.HKDLARLoginPopUpFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class ArFragmentBuilderModule_ContributesHKDLARLoginPopUpFragment {

    public interface HKDLARLoginPopUpFragmentSubcomponent extends b<HKDLARLoginPopUpFragment> {

        public interface Factory extends b.a<HKDLARLoginPopUpFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ArFragmentBuilderModule_ContributesHKDLARLoginPopUpFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(HKDLARLoginPopUpFragmentSubcomponent.Factory factory);
}
