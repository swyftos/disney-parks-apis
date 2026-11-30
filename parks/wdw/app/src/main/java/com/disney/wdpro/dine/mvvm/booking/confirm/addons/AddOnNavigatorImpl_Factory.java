package com.disney.wdpro.dine.mvvm.booking.confirm.addons;

import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;

/* JADX INFO: loaded from: classes33.dex */
public final class AddOnNavigatorImpl_Factory implements jm0.e<AddOnNavigatorImpl> {
    private final jm0.j<NavigatorProvider> navigatorProvider;

    private AddOnNavigatorImpl_Factory(jm0.j<NavigatorProvider> jVar) {
        this.navigatorProvider = jVar;
    }

    public static AddOnNavigatorImpl_Factory create(jm0.j<NavigatorProvider> jVar) {
        return new AddOnNavigatorImpl_Factory(jVar);
    }

    public static AddOnNavigatorImpl newInstance(NavigatorProvider navigatorProvider) {
        return new AddOnNavigatorImpl(navigatorProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnNavigatorImpl m139get() {
        return newInstance((NavigatorProvider) this.navigatorProvider.get());
    }
}
