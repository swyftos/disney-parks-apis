package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.booking.primary_selection.ui.DasPrimarySelectionFragment;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class DasPrimarySelectionFragmentModule_ContributeDasPrimarySelectionFragment {

    public interface DasPrimarySelectionFragmentSubcomponent extends dagger.android.b<DasPrimarySelectionFragment> {

        public interface Factory extends dagger.android.b.a<DasPrimarySelectionFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DasPrimarySelectionFragmentModule_ContributeDasPrimarySelectionFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(DasPrimarySelectionFragmentSubcomponent.Factory factory);
}
