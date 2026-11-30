package com.disney.wdpro.hawkeye.domain.guest.repository;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.domain.avatar.HawkeyeGuestAvatarConfig;
import com.disney.wdpro.ma.support.avatar.MAAvatarRepository;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class k implements tk0.e<j> {
    private final tk0.j<xt.a> apiClientProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<MAAvatarRepository> avatarRepositoryProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;
    private final tk0.j<ModelMapper<HawkeyeGuestAvatarConfig, List<HawkeyeHubGuest>>> mapperProvider;

    private k(tk0.j<xt.a> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<ModelMapper<HawkeyeGuestAvatarConfig, List<HawkeyeHubGuest>>> jVar3, tk0.j<MAAvatarRepository> jVar4, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar5, tk0.j<o> jVar6) {
        this.apiClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.mapperProvider = jVar3;
        this.avatarRepositoryProvider = jVar4;
        this.headlessApiProvider = jVar5;
        this.crashHelperProvider = jVar6;
    }

    public static k a(tk0.j<xt.a> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<ModelMapper<HawkeyeGuestAvatarConfig, List<HawkeyeHubGuest>>> jVar3, tk0.j<MAAvatarRepository> jVar4, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar5, tk0.j<o> jVar6) {
        return new k(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static j c(xt.a aVar, com.disney.wdpro.httpclient.authentication.f fVar, ModelMapper<HawkeyeGuestAvatarConfig, List<HawkeyeHubGuest>> modelMapper, MAAvatarRepository mAAvatarRepository, com.disney.wdpro.hawkeye.headless.api.c cVar, o oVar) {
        return new j(aVar, fVar, modelMapper, mAAvatarRepository, cVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((xt.a) this.apiClientProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (ModelMapper) this.mapperProvider.get(), (MAAvatarRepository) this.avatarRepositoryProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get(), (o) this.crashHelperProvider.get());
    }
}
