package com.disney.wdpro.ma.das.ui.detail.di;

import com.disney.wdpro.ma.das.ui.detail.ui.DasDetailFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class DasDetailFragmentModule_ContributeDasDetailFragment {

    public interface DasDetailFragmentSubcomponent extends b<DasDetailFragment> {

        public interface Factory extends b.a<DasDetailFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DasDetailFragmentModule_ContributeDasDetailFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DasDetailFragmentSubcomponent.Factory factory);
}
