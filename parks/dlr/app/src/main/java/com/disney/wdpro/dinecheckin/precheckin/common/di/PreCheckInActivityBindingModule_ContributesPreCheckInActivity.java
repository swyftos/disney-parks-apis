package com.disney.wdpro.dinecheckin.precheckin.common.di;

import com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public abstract class PreCheckInActivityBindingModule_ContributesPreCheckInActivity {

    public interface DinePreCheckInActivitySubcomponent extends b<DinePreCheckInActivity> {

        public interface Factory extends b.a<DinePreCheckInActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PreCheckInActivityBindingModule_ContributesPreCheckInActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DinePreCheckInActivitySubcomponent.Factory factory);
}
