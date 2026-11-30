package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.cancel.DasCancelActivity;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class DasUiAbstractModule_ContributeDasCancelActivity {

    public interface DasCancelActivitySubcomponent extends dagger.android.b<DasCancelActivity> {

        public interface Factory extends dagger.android.b.a<DasCancelActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DasUiAbstractModule_ContributeDasCancelActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(DasCancelActivitySubcomponent.Factory factory);
}
