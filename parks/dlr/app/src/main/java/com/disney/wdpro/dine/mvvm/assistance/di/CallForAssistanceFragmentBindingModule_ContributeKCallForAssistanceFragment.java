package com.disney.wdpro.dine.mvvm.assistance.di;

import com.disney.wdpro.dine.mvvm.assistance.KCallForAssistanceFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class CallForAssistanceFragmentBindingModule_ContributeKCallForAssistanceFragment {

    public interface KCallForAssistanceFragmentSubcomponent extends b<KCallForAssistanceFragment> {

        public interface Factory extends b.a<KCallForAssistanceFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CallForAssistanceFragmentBindingModule_ContributeKCallForAssistanceFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(KCallForAssistanceFragmentSubcomponent.Factory factory);
}
