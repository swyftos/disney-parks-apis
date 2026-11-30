package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.cancel.DasCancelActivity;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public abstract class DasUiAbstractModule_ContributeDasCancelActivity {

    public interface DasCancelActivitySubcomponent extends cl0.b<DasCancelActivity> {

        public interface Factory extends cl0.b.a<DasCancelActivity> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DasUiAbstractModule_ContributeDasCancelActivity() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(DasCancelActivitySubcomponent.Factory factory);
}
