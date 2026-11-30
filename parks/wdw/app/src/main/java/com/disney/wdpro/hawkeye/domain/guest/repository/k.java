package com.disney.wdpro.hawkeye.domain.guest.repository;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.domain.avatar.HawkeyeGuestAvatarConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.avatar.MAAvatarRepository;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public final class k implements jm0.e<j> {
    private final jm0.j<ku.a> apiClientProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<MAAvatarRepository> avatarRepositoryProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;
    private final jm0.j<ModelMapper<HawkeyeGuestAvatarConfig, List<HawkeyeHubGuest>>> mapperProvider;

    private k(jm0.j<ku.a> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<ModelMapper<HawkeyeGuestAvatarConfig, List<HawkeyeHubGuest>>> jVar3, jm0.j<MAAvatarRepository> jVar4, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar5, jm0.j<o> jVar6) {
        this.apiClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.mapperProvider = jVar3;
        this.avatarRepositoryProvider = jVar4;
        this.headlessApiProvider = jVar5;
        this.crashHelperProvider = jVar6;
    }

    public static k a(jm0.j<ku.a> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<ModelMapper<HawkeyeGuestAvatarConfig, List<HawkeyeHubGuest>>> jVar3, jm0.j<MAAvatarRepository> jVar4, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar5, jm0.j<o> jVar6) {
        return new k(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static j c(ku.a aVar, AuthenticationManager authenticationManager, ModelMapper<HawkeyeGuestAvatarConfig, List<HawkeyeHubGuest>> modelMapper, MAAvatarRepository mAAvatarRepository, com.disney.wdpro.hawkeye.headless.api.c cVar, o oVar) {
        return new j(aVar, authenticationManager, modelMapper, mAAvatarRepository, cVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((ku.a) this.apiClientProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (ModelMapper) this.mapperProvider.get(), (MAAvatarRepository) this.avatarRepositoryProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get(), (o) this.crashHelperProvider.get());
    }
}
