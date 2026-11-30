package com.disney.wdpro.dinecheckin.common.di;

import com.disney.wdpro.dinecheckin.checkin.BaseCheckInStackActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public abstract class DineCheckInHeaderActivityBindingModule_ContributesBaseCheckInStackActivity {

    public interface BaseCheckInStackActivitySubcomponent extends b<BaseCheckInStackActivity> {

        public interface Factory extends b.a<BaseCheckInStackActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DineCheckInHeaderActivityBindingModule_ContributesBaseCheckInStackActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(BaseCheckInStackActivitySubcomponent.Factory factory);
}
