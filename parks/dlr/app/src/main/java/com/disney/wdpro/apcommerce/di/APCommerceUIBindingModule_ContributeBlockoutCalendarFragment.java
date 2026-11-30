package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.BlockoutCalendarFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeBlockoutCalendarFragment {

    public interface BlockoutCalendarFragmentSubcomponent extends b<BlockoutCalendarFragment> {

        public interface Factory extends b.a<BlockoutCalendarFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeBlockoutCalendarFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(BlockoutCalendarFragmentSubcomponent.Factory factory);
}
