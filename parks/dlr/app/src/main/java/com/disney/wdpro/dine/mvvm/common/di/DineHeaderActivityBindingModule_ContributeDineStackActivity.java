package com.disney.wdpro.dine.mvvm.common.di;

import com.disney.wdpro.dine.mvvm.common.view.DineStackActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class DineHeaderActivityBindingModule_ContributeDineStackActivity {

    public interface DineStackActivitySubcomponent extends b<DineStackActivity> {

        public interface Factory extends b.a<DineStackActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DineHeaderActivityBindingModule_ContributeDineStackActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DineStackActivitySubcomponent.Factory factory);
}
