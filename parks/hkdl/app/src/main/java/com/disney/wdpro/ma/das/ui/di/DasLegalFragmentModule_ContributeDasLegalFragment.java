package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.booking.legal.DasLegalFragment;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public abstract class DasLegalFragmentModule_ContributeDasLegalFragment {

    public interface DasLegalFragmentSubcomponent extends cl0.b<DasLegalFragment> {

        public interface Factory extends cl0.b.a<DasLegalFragment> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DasLegalFragmentModule_ContributeDasLegalFragment() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(DasLegalFragmentSubcomponent.Factory factory);
}
