package com.disney.wdpro.ma.das.ui.booking.jam.di;

import com.disney.wdpro.ma.das.ui.booking.jam.DasJamFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class DasJamFragmentModule_ContributeDasJamFragment {

    public interface DasJamFragmentSubcomponent extends b<DasJamFragment> {

        public interface Factory extends b.a<DasJamFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DasJamFragmentModule_ContributeDasJamFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DasJamFragmentSubcomponent.Factory factory);
}
