package com.disney.wdpro.commerce.admissionsoverview.api.cms;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.secommerce.service.model.SpecialEventsEnvironment;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class CMSApiClientImpl_Factory implements e<CMSApiClientImpl> {
    private final j<o> crashHelperProvider;
    private final j<SpecialEventsEnvironment> environmentProvider;
    private final j<x> oAuthApiClientProvider;

    private CMSApiClientImpl_Factory(j<x> jVar, j<SpecialEventsEnvironment> jVar2, j<o> jVar3) {
        this.oAuthApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static CMSApiClientImpl_Factory create(j<x> jVar, j<SpecialEventsEnvironment> jVar2, j<o> jVar3) {
        return new CMSApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static CMSApiClientImpl newInstance(x xVar, SpecialEventsEnvironment specialEventsEnvironment, o oVar) {
        return new CMSApiClientImpl(xVar, specialEventsEnvironment, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CMSApiClientImpl m0get() {
        return newInstance((x) this.oAuthApiClientProvider.get(), (SpecialEventsEnvironment) this.environmentProvider.get(), (o) this.crashHelperProvider.get());
    }
}
