package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.menu_list.ui.fragments.MenuListFragmentLanding;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OppDineAbstractModule_ContributesMenuListFragmentLanding {

    public interface MenuListFragmentLandingSubcomponent extends dagger.android.b<MenuListFragmentLanding> {

        public interface Factory extends dagger.android.b.a<MenuListFragmentLanding> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OppDineAbstractModule_ContributesMenuListFragmentLanding() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MenuListFragmentLandingSubcomponent.Factory factory);
}
