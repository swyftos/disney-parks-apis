package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.menu_list.ui.fragments.MenuListFragment;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OppDineAbstractModule_ContributesMenuListFragment {

    public interface MenuListFragmentSubcomponent extends dagger.android.b<MenuListFragment> {

        public interface Factory extends dagger.android.b.a<MenuListFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OppDineAbstractModule_ContributesMenuListFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MenuListFragmentSubcomponent.Factory factory);
}
