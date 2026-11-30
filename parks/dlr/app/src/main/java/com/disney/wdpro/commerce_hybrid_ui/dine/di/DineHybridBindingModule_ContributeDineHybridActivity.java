package com.disney.wdpro.commerce_hybrid_ui.dine.di;

import com.disney.wdpro.commerce_hybrid_ui.dine.activities.DineHybridActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public abstract class DineHybridBindingModule_ContributeDineHybridActivity {

    public interface DineHybridActivitySubcomponent extends b<DineHybridActivity> {

        public interface Factory extends b.a<DineHybridActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DineHybridBindingModule_ContributeDineHybridActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DineHybridActivitySubcomponent.Factory factory);
}
