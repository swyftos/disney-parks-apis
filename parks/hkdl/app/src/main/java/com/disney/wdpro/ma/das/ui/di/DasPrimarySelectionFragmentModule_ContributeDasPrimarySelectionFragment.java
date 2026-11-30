package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.booking.primary_selection.ui.DasPrimarySelectionFragment;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public abstract class DasPrimarySelectionFragmentModule_ContributeDasPrimarySelectionFragment {

    public interface DasPrimarySelectionFragmentSubcomponent extends cl0.b<DasPrimarySelectionFragment> {

        public interface Factory extends cl0.b.a<DasPrimarySelectionFragment> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DasPrimarySelectionFragmentModule_ContributeDasPrimarySelectionFragment() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(DasPrimarySelectionFragmentSubcomponent.Factory factory);
}
