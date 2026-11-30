package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.StaticBlockoutCalendarFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeStaticBlockoutCalendarFragment {

    public interface StaticBlockoutCalendarFragmentSubcomponent extends b<StaticBlockoutCalendarFragment> {

        public interface Factory extends b.a<StaticBlockoutCalendarFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeStaticBlockoutCalendarFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(StaticBlockoutCalendarFragmentSubcomponent.Factory factory);
}
