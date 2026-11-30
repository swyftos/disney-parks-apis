package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.detail.DasDetailActivity;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class DasUiAbstractModule_ContributeDasDetailActivity {

    public interface DasDetailActivitySubcomponent extends dagger.android.b<DasDetailActivity> {

        public interface Factory extends dagger.android.b.a<DasDetailActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DasUiAbstractModule_ContributeDasDetailActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(DasDetailActivitySubcomponent.Factory factory);
}
