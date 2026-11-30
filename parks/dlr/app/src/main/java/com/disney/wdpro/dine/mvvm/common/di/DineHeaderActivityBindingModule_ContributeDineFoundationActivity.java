package com.disney.wdpro.dine.mvvm.common.di;

import com.disney.wdpro.dine.mvvm.common.view.DineFoundationActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class DineHeaderActivityBindingModule_ContributeDineFoundationActivity {

    public interface DineFoundationActivitySubcomponent extends b<DineFoundationActivity> {

        public interface Factory extends b.a<DineFoundationActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DineHeaderActivityBindingModule_ContributeDineFoundationActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DineFoundationActivitySubcomponent.Factory factory);
}
