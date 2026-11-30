package com.disney.wdpro.dine.mvvm.modify.confirm.di;

import com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class ModifyConfirmFragmentBindingModule_ContributeModifyConfirmFragment {

    public interface ModifyConfirmFragmentSubcomponent extends b<ModifyConfirmFragment> {

        public interface Factory extends b.a<ModifyConfirmFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ModifyConfirmFragmentBindingModule_ContributeModifyConfirmFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ModifyConfirmFragmentSubcomponent.Factory factory);
}
