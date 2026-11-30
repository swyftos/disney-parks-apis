package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case;

import com.disney.wdpro.hawkeye.ui.link.HawkeyeLinkingFlowPassThroughInformation;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements jm0.e<a> {
    private final j<HawkeyeLinkingFlowPassThroughInformation> linkingFlowPassThroughInformationProvider;
    private final j<sw.a> softwareUpdateScreenConfigFactoryProvider;

    private b(j<sw.a> jVar, j<HawkeyeLinkingFlowPassThroughInformation> jVar2) {
        this.softwareUpdateScreenConfigFactoryProvider = jVar;
        this.linkingFlowPassThroughInformationProvider = jVar2;
    }

    public static b a(j<sw.a> jVar, j<HawkeyeLinkingFlowPassThroughInformation> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(sw.a aVar, HawkeyeLinkingFlowPassThroughInformation hawkeyeLinkingFlowPassThroughInformation) {
        return new a(aVar, hawkeyeLinkingFlowPassThroughInformation);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((sw.a) this.softwareUpdateScreenConfigFactoryProvider.get(), (HawkeyeLinkingFlowPassThroughInformation) this.linkingFlowPassThroughInformationProvider.get());
    }
}
