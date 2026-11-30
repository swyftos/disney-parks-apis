package com.disney.wdpro.dine.mvvm.modify.di;

import com.disney.wdpro.dine.mvvm.modify.ModifyReservationFlowActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class ModifyReservationActivityBindingModule_ContributeModifyReservationFlowActivity {

    public interface ModifyReservationFlowActivitySubcomponent extends b<ModifyReservationFlowActivity> {

        public interface Factory extends b.a<ModifyReservationFlowActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ModifyReservationActivityBindingModule_ContributeModifyReservationFlowActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ModifyReservationFlowActivitySubcomponent.Factory factory);
}
