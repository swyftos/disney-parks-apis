package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.booking.legal.DasLegalFragment;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class DasLegalFragmentModule_ContributeDasLegalFragment {

    public interface DasLegalFragmentSubcomponent extends dagger.android.b<DasLegalFragment> {

        public interface Factory extends dagger.android.b.a<DasLegalFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DasLegalFragmentModule_ContributeDasLegalFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(DasLegalFragmentSubcomponent.Factory factory);
}
