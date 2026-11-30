package com.disney.wdpro.hawkeye.domain.guest.repository;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.avatar.MAAvatarRepository;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: classes33.dex */
public final class d implements jm0.e<c> {
    private final jm0.j<ku.a> apiClientProvider;
    private final jm0.j<qs.a<HawkeyeAssignableGuestsInfo>> assignableGuestsCacheProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<MAAvatarRepository> avatarRepositoryProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<ModelMapper<c.AssignableGuestResponseConfig, HawkeyeAssignableGuestsInfo>> mapperProvider;

    private d(jm0.j<ku.a> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<ModelMapper<c.AssignableGuestResponseConfig, HawkeyeAssignableGuestsInfo>> jVar3, jm0.j<MAAvatarRepository> jVar4, jm0.j<qs.a<HawkeyeAssignableGuestsInfo>> jVar5, jm0.j<o> jVar6) {
        this.apiClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.mapperProvider = jVar3;
        this.avatarRepositoryProvider = jVar4;
        this.assignableGuestsCacheProvider = jVar5;
        this.crashHelperProvider = jVar6;
    }

    public static d a(jm0.j<ku.a> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<ModelMapper<c.AssignableGuestResponseConfig, HawkeyeAssignableGuestsInfo>> jVar3, jm0.j<MAAvatarRepository> jVar4, jm0.j<qs.a<HawkeyeAssignableGuestsInfo>> jVar5, jm0.j<o> jVar6) {
        return new d(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static c c(ku.a aVar, AuthenticationManager authenticationManager, ModelMapper<c.AssignableGuestResponseConfig, HawkeyeAssignableGuestsInfo> modelMapper, MAAvatarRepository mAAvatarRepository, qs.a<HawkeyeAssignableGuestsInfo> aVar2, o oVar) {
        return new c(aVar, authenticationManager, modelMapper, mAAvatarRepository, aVar2, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((ku.a) this.apiClientProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (ModelMapper) this.mapperProvider.get(), (MAAvatarRepository) this.avatarRepositoryProvider.get(), (qs.a) this.assignableGuestsCacheProvider.get(), (o) this.crashHelperProvider.get());
    }
}
