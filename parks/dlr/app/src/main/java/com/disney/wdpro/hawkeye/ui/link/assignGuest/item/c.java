package com.disney.wdpro.hawkeye.ui.link.assignGuest.item;

import com.disney.wdpro.ma.view_commons.configs.MAContainerConfigFactory;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c implements tk0.e<b> {
    private final j<MAContainerConfigFactory> containerConfigFactoryProvider;
    private final j<tq.b<er.a>> contentRepositoryProvider;

    private c(j<tq.b<er.a>> jVar, j<MAContainerConfigFactory> jVar2) {
        this.contentRepositoryProvider = jVar;
        this.containerConfigFactoryProvider = jVar2;
    }

    public static c a(j<tq.b<er.a>> jVar, j<MAContainerConfigFactory> jVar2) {
        return new c(jVar, jVar2);
    }

    public static b c(tq.b<er.a> bVar, MAContainerConfigFactory mAContainerConfigFactory) {
        return new b(bVar, mAContainerConfigFactory);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((tq.b) this.contentRepositoryProvider.get(), (MAContainerConfigFactory) this.containerConfigFactoryProvider.get());
    }
}
