package com.disney.wdpro.eservices_ui.resort.component;

import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ResortUIDetailModule_ContributeCallDialogFragment {

    public interface CallDialogFragmentSubcomponent extends b<CallDialogFragment> {

        public interface Factory extends b.a<CallDialogFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortUIDetailModule_ContributeCallDialogFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(CallDialogFragmentSubcomponent.Factory factory);
}
