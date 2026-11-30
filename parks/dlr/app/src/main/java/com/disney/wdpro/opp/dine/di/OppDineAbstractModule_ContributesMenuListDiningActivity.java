package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.menu_list.ui.activities.MenuListDiningActivity;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OppDineAbstractModule_ContributesMenuListDiningActivity {

    public interface MenuListDiningActivitySubcomponent extends dagger.android.b<MenuListDiningActivity> {

        public interface Factory extends dagger.android.b.a<MenuListDiningActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OppDineAbstractModule_ContributesMenuListDiningActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MenuListDiningActivitySubcomponent.Factory factory);
}
