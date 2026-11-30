package com.disney.wdpro.dine.mvvm.assistance.di;

import com.disney.wdpro.dine.mvvm.assistance.CallForAssistanceStackActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class CallForAssistanceActivityBindingModule_ContributeCallForAssistanceStackActivity {

    public interface CallForAssistanceStackActivitySubcomponent extends b<CallForAssistanceStackActivity> {

        public interface Factory extends b.a<CallForAssistanceStackActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CallForAssistanceActivityBindingModule_ContributeCallForAssistanceStackActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(CallForAssistanceStackActivitySubcomponent.Factory factory);
}
