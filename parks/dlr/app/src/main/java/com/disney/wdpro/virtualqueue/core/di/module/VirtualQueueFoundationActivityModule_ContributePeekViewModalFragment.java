package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.fragments.PeekViewModalFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public abstract class VirtualQueueFoundationActivityModule_ContributePeekViewModalFragment {

    public interface PeekViewModalFragmentSubcomponent extends b<PeekViewModalFragment> {

        public interface Factory extends b.a<PeekViewModalFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private VirtualQueueFoundationActivityModule_ContributePeekViewModalFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(PeekViewModalFragmentSubcomponent.Factory factory);
}
