package com.disney.wdpro.eservices_ui.resort.component;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeHalfStackFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ResortUIDetailModule_ContributeSelfEncodeHalfStackFragment {

    public interface SelfEncodeHalfStackFragmentSubcomponent extends b<SelfEncodeHalfStackFragment> {

        public interface Factory extends b.a<SelfEncodeHalfStackFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortUIDetailModule_ContributeSelfEncodeHalfStackFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SelfEncodeHalfStackFragmentSubcomponent.Factory factory);
}
