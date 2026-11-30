package com.disney.wdpro.commerce_hybrid_ui.annual_passes.di;

import com.disney.wdpro.commerce_hybrid_ui.annual_passes.activities.APHybridActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public abstract class APHybridBindingModule_ContributeAPHybridActivity {

    public interface APHybridActivitySubcomponent extends b<APHybridActivity> {

        public interface Factory extends b.a<APHybridActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APHybridBindingModule_ContributeAPHybridActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(APHybridActivitySubcomponent.Factory factory);
}
