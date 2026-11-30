package com.disney.hkdlprofile.di;

import cl0.b;
import com.disney.hkdlprofile.common.HKDLBaseActivity;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class ProfileActivityBuilderModule_ContributesHKDLBaseActivity {

    public interface HKDLBaseActivitySubcomponent extends b<HKDLBaseActivity> {

        public interface Factory extends b.a<HKDLBaseActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileActivityBuilderModule_ContributesHKDLBaseActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(HKDLBaseActivitySubcomponent.Factory factory);
}
