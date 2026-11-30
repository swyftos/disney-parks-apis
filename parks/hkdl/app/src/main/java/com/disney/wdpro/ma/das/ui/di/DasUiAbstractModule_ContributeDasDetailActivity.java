package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.detail.DasDetailActivity;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public abstract class DasUiAbstractModule_ContributeDasDetailActivity {

    public interface DasDetailActivitySubcomponent extends cl0.b<DasDetailActivity> {

        public interface Factory extends cl0.b.a<DasDetailActivity> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DasUiAbstractModule_ContributeDasDetailActivity() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(DasDetailActivitySubcomponent.Factory factory);
}
