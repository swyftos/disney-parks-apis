package com.disney.wdpro.dine.mvvm.booking.confirm.partymix;

import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;

/* JADX INFO: loaded from: classes33.dex */
public final class PartyMixNavigatorImpl_Factory implements jm0.e<PartyMixNavigatorImpl> {
    private final jm0.j<NavigatorProvider> navigatorProvider;

    private PartyMixNavigatorImpl_Factory(jm0.j<NavigatorProvider> jVar) {
        this.navigatorProvider = jVar;
    }

    public static PartyMixNavigatorImpl_Factory create(jm0.j<NavigatorProvider> jVar) {
        return new PartyMixNavigatorImpl_Factory(jVar);
    }

    public static PartyMixNavigatorImpl newInstance(NavigatorProvider navigatorProvider) {
        return new PartyMixNavigatorImpl(navigatorProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartyMixNavigatorImpl m181get() {
        return newInstance((NavigatorProvider) this.navigatorProvider.get());
    }
}
