package com.disney.wdpro.opp.dine.common;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public final class MenuFooterDisclaimerMapper_Factory implements e<MenuFooterDisclaimerMapper> {
    private final j<LocalMenuDisclaimerProvider> localMenuDisclaimerProvider;

    private MenuFooterDisclaimerMapper_Factory(j<LocalMenuDisclaimerProvider> jVar) {
        this.localMenuDisclaimerProvider = jVar;
    }

    public static MenuFooterDisclaimerMapper_Factory create(j<LocalMenuDisclaimerProvider> jVar) {
        return new MenuFooterDisclaimerMapper_Factory(jVar);
    }

    public static MenuFooterDisclaimerMapper newInstance(LocalMenuDisclaimerProvider localMenuDisclaimerProvider) {
        return new MenuFooterDisclaimerMapper(localMenuDisclaimerProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MenuFooterDisclaimerMapper m41get() {
        return newInstance((LocalMenuDisclaimerProvider) this.localMenuDisclaimerProvider.get());
    }
}
