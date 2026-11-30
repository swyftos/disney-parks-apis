package com.disney.hkdlprofile.di;

import cl0.b;
import com.disney.hkdlprofile.common.HKDLBaseFragment;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class ProfileFragmentBuilderModule_ContributesHKDLBaseFragment {

    public interface HKDLBaseFragmentSubcomponent extends b<HKDLBaseFragment> {

        public interface Factory extends b.a<HKDLBaseFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileFragmentBuilderModule_ContributesHKDLBaseFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(HKDLBaseFragmentSubcomponent.Factory factory);
}
