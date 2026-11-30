package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.squareup.otto.Bus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ImportantDetailsPresenter_Factory implements e<ImportantDetailsPresenter> {
    private final j<k> analyticsHelperProvider;
    private final j<Bus> busProvider;
    private final j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final j<o> crashHelperProvider;

    private ImportantDetailsPresenter_Factory(j<Bus> jVar, j<k> jVar2, j<o> jVar3, j<com.disney.wdpro.commons.j> jVar4) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.commonsEnvironmentProvider = jVar4;
    }

    public static ImportantDetailsPresenter_Factory create(j<Bus> jVar, j<k> jVar2, j<o> jVar3, j<com.disney.wdpro.commons.j> jVar4) {
        return new ImportantDetailsPresenter_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static ImportantDetailsPresenter newInstance(Bus bus, k kVar, o oVar, com.disney.wdpro.commons.j jVar) {
        return new ImportantDetailsPresenter(bus, kVar, oVar, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ImportantDetailsPresenter m49get() {
        return newInstance((Bus) this.busProvider.get(), (k) this.analyticsHelperProvider.get(), (o) this.crashHelperProvider.get(), (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
    }
}
