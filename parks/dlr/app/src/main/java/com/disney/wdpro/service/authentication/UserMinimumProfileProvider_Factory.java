package com.disney.wdpro.service.authentication;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.httpclient.authentication.h;
import com.disney.wdpro.httpclient.authentication.o;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.service.model.ProfileEnvironment;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class UserMinimumProfileProvider_Factory implements e<UserMinimumProfileProvider> {
    private final j<h> accountManagerProvider;
    private final j<k> analyticsHelperProvider;
    private final j<a> disneyLocaleProvider;
    private final j<l> httpApiClientProvider;
    private final j<ProfileEnvironment> profileEnvironmentProvider;
    private final j<o> userDataStorageProvider;

    private UserMinimumProfileProvider_Factory(j<l> jVar, j<ProfileEnvironment> jVar2, j<a> jVar3, j<h> jVar4, j<k> jVar5, j<o> jVar6) {
        this.httpApiClientProvider = jVar;
        this.profileEnvironmentProvider = jVar2;
        this.disneyLocaleProvider = jVar3;
        this.accountManagerProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.userDataStorageProvider = jVar6;
    }

    public static UserMinimumProfileProvider_Factory create(j<l> jVar, j<ProfileEnvironment> jVar2, j<a> jVar3, j<h> jVar4, j<k> jVar5, j<o> jVar6) {
        return new UserMinimumProfileProvider_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static UserMinimumProfileProvider newInstance(l lVar, ProfileEnvironment profileEnvironment, a aVar, h hVar, k kVar, o oVar) {
        return new UserMinimumProfileProvider(lVar, profileEnvironment, aVar, hVar, kVar, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UserMinimumProfileProvider m47get() {
        return newInstance((l) this.httpApiClientProvider.get(), (ProfileEnvironment) this.profileEnvironmentProvider.get(), (a) this.disneyLocaleProvider.get(), (h) this.accountManagerProvider.get(), (k) this.analyticsHelperProvider.get(), (o) this.userDataStorageProvider.get());
    }
}
