package com.disney.wdpro.dine.mvvm.booking.confirm.partymix;

import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class PartyMixNavigatorImpl_Factory implements tk0.e<PartyMixNavigatorImpl> {
    private final tk0.j<NavigatorProvider> navigatorProvider;

    private PartyMixNavigatorImpl_Factory(tk0.j<NavigatorProvider> jVar) {
        this.navigatorProvider = jVar;
    }

    public static PartyMixNavigatorImpl_Factory create(tk0.j<NavigatorProvider> jVar) {
        return new PartyMixNavigatorImpl_Factory(jVar);
    }

    public static PartyMixNavigatorImpl newInstance(NavigatorProvider navigatorProvider) {
        return new PartyMixNavigatorImpl(navigatorProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartyMixNavigatorImpl m142get() {
        return newInstance((NavigatorProvider) this.navigatorProvider.get());
    }
}
