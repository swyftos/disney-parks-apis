package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.mypurchase.record.DPAPurchaseRecordFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceFragmentBuilderModule_ContributesDpaPurchaseRecordFragment {

    public interface DPAPurchaseRecordFragmentSubcomponent extends b<DPAPurchaseRecordFragment> {

        public interface Factory extends b.a<DPAPurchaseRecordFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceFragmentBuilderModule_ContributesDpaPurchaseRecordFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DPAPurchaseRecordFragmentSubcomponent.Factory factory);
}
