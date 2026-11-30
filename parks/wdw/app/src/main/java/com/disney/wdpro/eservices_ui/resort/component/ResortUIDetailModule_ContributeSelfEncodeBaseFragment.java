package com.disney.wdpro.eservices_ui.resort.component;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.base.SelfEncodeBaseFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ResortUIDetailModule_ContributeSelfEncodeBaseFragment {

    public interface SelfEncodeBaseFragmentSubcomponent extends b<SelfEncodeBaseFragment> {

        public interface Factory extends b.a<SelfEncodeBaseFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortUIDetailModule_ContributeSelfEncodeBaseFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SelfEncodeBaseFragmentSubcomponent.Factory factory);
}
