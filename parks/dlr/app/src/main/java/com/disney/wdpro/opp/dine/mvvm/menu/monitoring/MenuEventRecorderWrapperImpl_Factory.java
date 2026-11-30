package com.disney.wdpro.opp.dine.mvvm.menu.monitoring;

import com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherEventRecorders;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MenuEventRecorderWrapperImpl_Factory implements e<MenuEventRecorderWrapperImpl> {
    private final j<BuyFlowLauncherEventRecorders> eventRecordersProvider;

    private MenuEventRecorderWrapperImpl_Factory(j<BuyFlowLauncherEventRecorders> jVar) {
        this.eventRecordersProvider = jVar;
    }

    public static MenuEventRecorderWrapperImpl_Factory create(j<BuyFlowLauncherEventRecorders> jVar) {
        return new MenuEventRecorderWrapperImpl_Factory(jVar);
    }

    public static MenuEventRecorderWrapperImpl newInstance(BuyFlowLauncherEventRecorders buyFlowLauncherEventRecorders) {
        return new MenuEventRecorderWrapperImpl(buyFlowLauncherEventRecorders);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MenuEventRecorderWrapperImpl m226get() {
        return newInstance((BuyFlowLauncherEventRecorders) this.eventRecordersProvider.get());
    }
}
