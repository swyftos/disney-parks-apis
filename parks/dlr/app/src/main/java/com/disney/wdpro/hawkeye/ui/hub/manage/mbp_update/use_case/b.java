package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case;

import com.disney.wdpro.hawkeye.ui.link.HawkeyeLinkingFlowPassThroughInformation;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b implements tk0.e<a> {
    private final j<HawkeyeLinkingFlowPassThroughInformation> linkingFlowPassThroughInformationProvider;
    private final j<fw.a> softwareUpdateScreenConfigFactoryProvider;

    private b(j<fw.a> jVar, j<HawkeyeLinkingFlowPassThroughInformation> jVar2) {
        this.softwareUpdateScreenConfigFactoryProvider = jVar;
        this.linkingFlowPassThroughInformationProvider = jVar2;
    }

    public static b a(j<fw.a> jVar, j<HawkeyeLinkingFlowPassThroughInformation> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(fw.a aVar, HawkeyeLinkingFlowPassThroughInformation hawkeyeLinkingFlowPassThroughInformation) {
        return new a(aVar, hawkeyeLinkingFlowPassThroughInformation);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((fw.a) this.softwareUpdateScreenConfigFactoryProvider.get(), (HawkeyeLinkingFlowPassThroughInformation) this.linkingFlowPassThroughInformationProvider.get());
    }
}
