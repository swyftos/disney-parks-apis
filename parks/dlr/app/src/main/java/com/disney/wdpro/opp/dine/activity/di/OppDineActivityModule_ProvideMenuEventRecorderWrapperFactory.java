package com.disney.wdpro.opp.dine.activity.di;

import com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapper;
import com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineActivityModule_ProvideMenuEventRecorderWrapperFactory implements e<MenuEventRecorderWrapper> {
    private final j<MenuEventRecorderWrapperImpl> implProvider;
    private final OppDineActivityModule module;

    private OppDineActivityModule_ProvideMenuEventRecorderWrapperFactory(OppDineActivityModule oppDineActivityModule, j<MenuEventRecorderWrapperImpl> jVar) {
        this.module = oppDineActivityModule;
        this.implProvider = jVar;
    }

    public static OppDineActivityModule_ProvideMenuEventRecorderWrapperFactory create(OppDineActivityModule oppDineActivityModule, j<MenuEventRecorderWrapperImpl> jVar) {
        return new OppDineActivityModule_ProvideMenuEventRecorderWrapperFactory(oppDineActivityModule, jVar);
    }

    public static MenuEventRecorderWrapper provideMenuEventRecorderWrapper(OppDineActivityModule oppDineActivityModule, MenuEventRecorderWrapperImpl menuEventRecorderWrapperImpl) {
        return (MenuEventRecorderWrapper) i.e(oppDineActivityModule.provideMenuEventRecorderWrapper(menuEventRecorderWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MenuEventRecorderWrapper m976get() {
        return provideMenuEventRecorderWrapper(this.module, (MenuEventRecorderWrapperImpl) this.implProvider.get());
    }
}
