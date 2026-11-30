package com.disney.wdpro.opp.dine.mvvm.cart.data.api.ddp_entitlements;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url.MooUrlBuilder;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import tk0.e;
import tk0.j;
import yp.b;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class DdpEntitlementsApiImpl_Factory implements e<DdpEntitlementsApiImpl> {
    private final j<String> appVersionNameProvider;
    private final j<f> authenticationManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<h.a> decoderProvider;
    private final j<b> dispatcherProvider;
    private final j<y> oAuthApiClientProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<x> timeProvider;
    private final j<MooUrlBuilder> urlBuilderProvider;

    private DdpEntitlementsApiImpl_Factory(j<x> jVar, j<f> jVar2, j<ProfileManager> jVar3, j<MooUrlBuilder> jVar4, j<y> jVar5, j<h.a> jVar6, j<String> jVar7, j<o> jVar8, j<b> jVar9) {
        this.timeProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.profileManagerProvider = jVar3;
        this.urlBuilderProvider = jVar4;
        this.oAuthApiClientProvider = jVar5;
        this.decoderProvider = jVar6;
        this.appVersionNameProvider = jVar7;
        this.crashHelperProvider = jVar8;
        this.dispatcherProvider = jVar9;
    }

    public static DdpEntitlementsApiImpl_Factory create(j<x> jVar, j<f> jVar2, j<ProfileManager> jVar3, j<MooUrlBuilder> jVar4, j<y> jVar5, j<h.a> jVar6, j<String> jVar7, j<o> jVar8, j<b> jVar9) {
        return new DdpEntitlementsApiImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static DdpEntitlementsApiImpl newInstance(x xVar, f fVar, ProfileManager profileManager, MooUrlBuilder mooUrlBuilder, y yVar, h.a aVar, String str, o oVar, b bVar) {
        return new DdpEntitlementsApiImpl(xVar, fVar, profileManager, mooUrlBuilder, yVar, aVar, str, oVar, bVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DdpEntitlementsApiImpl m38get() {
        return newInstance((x) this.timeProvider.get(), (f) this.authenticationManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (MooUrlBuilder) this.urlBuilderProvider.get(), (y) this.oAuthApiClientProvider.get(), (h.a) this.decoderProvider.get(), (String) this.appVersionNameProvider.get(), (o) this.crashHelperProvider.get(), (b) this.dispatcherProvider.get());
    }
}
