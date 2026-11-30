package com.disney.id.android.network.interceptors;

import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.session.SessionProviderHolder;
import com.disney.id.android.core.utilities.ServerTimeHolder;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class AuthorizationInterceptor_MembersInjector implements sk0.b<AuthorizationInterceptor> {
    private final j<RegisteredDeviceHolder> deviceHolderProvider;
    private final j<ServerTimeHolder> serverTimeHolderProvider;
    private final j<SessionProviderHolder> sessionProviderHolderProvider;
    private final j<SiteConfigHolder> siteConfigHolderProvider;
    private final j<Stumper> stumperProvider;

    private AuthorizationInterceptor_MembersInjector(j<Stumper> jVar, j<RegisteredDeviceHolder> jVar2, j<SiteConfigHolder> jVar3, j<SessionProviderHolder> jVar4, j<ServerTimeHolder> jVar5) {
        this.stumperProvider = jVar;
        this.deviceHolderProvider = jVar2;
        this.siteConfigHolderProvider = jVar3;
        this.sessionProviderHolderProvider = jVar4;
        this.serverTimeHolderProvider = jVar5;
    }

    public static sk0.b<AuthorizationInterceptor> create(j<Stumper> jVar, j<RegisteredDeviceHolder> jVar2, j<SiteConfigHolder> jVar3, j<SessionProviderHolder> jVar4, j<ServerTimeHolder> jVar5) {
        return new AuthorizationInterceptor_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static void injectDeviceHolder(AuthorizationInterceptor authorizationInterceptor, RegisteredDeviceHolder registeredDeviceHolder) {
        authorizationInterceptor.deviceHolder = registeredDeviceHolder;
    }

    public static void injectServerTimeHolder(AuthorizationInterceptor authorizationInterceptor, ServerTimeHolder serverTimeHolder) {
        authorizationInterceptor.serverTimeHolder = serverTimeHolder;
    }

    public static void injectSessionProviderHolder(AuthorizationInterceptor authorizationInterceptor, SessionProviderHolder sessionProviderHolder) {
        authorizationInterceptor.sessionProviderHolder = sessionProviderHolder;
    }

    public static void injectSiteConfigHolder(AuthorizationInterceptor authorizationInterceptor, SiteConfigHolder siteConfigHolder) {
        authorizationInterceptor.siteConfigHolder = siteConfigHolder;
    }

    public static void injectStumper(AuthorizationInterceptor authorizationInterceptor, Stumper stumper) {
        authorizationInterceptor.stumper = stumper;
    }

    public void injectMembers(AuthorizationInterceptor authorizationInterceptor) {
        injectStumper(authorizationInterceptor, (Stumper) this.stumperProvider.get());
        injectDeviceHolder(authorizationInterceptor, (RegisteredDeviceHolder) this.deviceHolderProvider.get());
        injectSiteConfigHolder(authorizationInterceptor, (SiteConfigHolder) this.siteConfigHolderProvider.get());
        injectSessionProviderHolder(authorizationInterceptor, (SessionProviderHolder) this.sessionProviderHolderProvider.get());
        injectServerTimeHolder(authorizationInterceptor, (ServerTimeHolder) this.serverTimeHolderProvider.get());
    }
}
