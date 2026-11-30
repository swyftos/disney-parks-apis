package com.disney.wdpro.hawkeye.ui.link.assignGuest.item;

import com.disney.wdpro.ma.view_commons.configs.MAContainerConfigFactory;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements jm0.e<b> {
    private final j<MAContainerConfigFactory> containerConfigFactoryProvider;
    private final j<hr.b<sr.a>> contentRepositoryProvider;

    private c(j<hr.b<sr.a>> jVar, j<MAContainerConfigFactory> jVar2) {
        this.contentRepositoryProvider = jVar;
        this.containerConfigFactoryProvider = jVar2;
    }

    public static c a(j<hr.b<sr.a>> jVar, j<MAContainerConfigFactory> jVar2) {
        return new c(jVar, jVar2);
    }

    public static b c(hr.b<sr.a> bVar, MAContainerConfigFactory mAContainerConfigFactory) {
        return new b(bVar, mAContainerConfigFactory);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((hr.b) this.contentRepositoryProvider.get(), (MAContainerConfigFactory) this.containerConfigFactoryProvider.get());
    }
}
