package com.disney.wdpro.hawkeye.domain.guest.repository;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.ma.support.avatar.MAAvatarRepository;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class d implements tk0.e<c> {
    private final tk0.j<xt.a> apiClientProvider;
    private final tk0.j<cs.a<HawkeyeAssignableGuestsInfo>> assignableGuestsCacheProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<MAAvatarRepository> avatarRepositoryProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<ModelMapper<c.AssignableGuestResponseConfig, HawkeyeAssignableGuestsInfo>> mapperProvider;

    private d(tk0.j<xt.a> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<ModelMapper<c.AssignableGuestResponseConfig, HawkeyeAssignableGuestsInfo>> jVar3, tk0.j<MAAvatarRepository> jVar4, tk0.j<cs.a<HawkeyeAssignableGuestsInfo>> jVar5, tk0.j<o> jVar6) {
        this.apiClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.mapperProvider = jVar3;
        this.avatarRepositoryProvider = jVar4;
        this.assignableGuestsCacheProvider = jVar5;
        this.crashHelperProvider = jVar6;
    }

    public static d a(tk0.j<xt.a> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<ModelMapper<c.AssignableGuestResponseConfig, HawkeyeAssignableGuestsInfo>> jVar3, tk0.j<MAAvatarRepository> jVar4, tk0.j<cs.a<HawkeyeAssignableGuestsInfo>> jVar5, tk0.j<o> jVar6) {
        return new d(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static c c(xt.a aVar, com.disney.wdpro.httpclient.authentication.f fVar, ModelMapper<c.AssignableGuestResponseConfig, HawkeyeAssignableGuestsInfo> modelMapper, MAAvatarRepository mAAvatarRepository, cs.a<HawkeyeAssignableGuestsInfo> aVar2, o oVar) {
        return new c(aVar, fVar, modelMapper, mAAvatarRepository, aVar2, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((xt.a) this.apiClientProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (ModelMapper) this.mapperProvider.get(), (MAAvatarRepository) this.avatarRepositoryProvider.get(), (cs.a) this.assignableGuestsCacheProvider.get(), (o) this.crashHelperProvider.get());
    }
}
