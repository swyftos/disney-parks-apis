package com.disney.wdpro.dine.mvvm.booking.di;

import com.disney.wdpro.dine.mvvm.booking.DineSearchActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class DineSearchActivityBindingModule_ContributeDineSearchActivity {

    public interface DineSearchActivitySubcomponent extends b<DineSearchActivity> {

        public interface Factory extends b.a<DineSearchActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DineSearchActivityBindingModule_ContributeDineSearchActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DineSearchActivitySubcomponent.Factory factory);
}
