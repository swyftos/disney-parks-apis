package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public abstract class WaitTimeFragmentBindingModule_ContributesWaitTimeFragment {

    public interface WaitTimeFragmentSubcomponent extends b<WaitTimeFragment> {

        public interface Factory extends b.a<WaitTimeFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private WaitTimeFragmentBindingModule_ContributesWaitTimeFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(WaitTimeFragmentSubcomponent.Factory factory);
}
