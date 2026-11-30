package com.disney.id.android.network.interceptors;

import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.session.SessionProviderHolder;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class GraphAuthorizationInterceptor_MembersInjector implements bl0.b<GraphAuthorizationInterceptor> {
    private final j<RegisteredDeviceHolder> deviceHolderProvider;
    private final j<SessionProviderHolder> sessionProviderHolderProvider;
    private final j<SiteConfigHolder> siteConfigHolderProvider;
    private final j<Stumper> stumperProvider;

    private GraphAuthorizationInterceptor_MembersInjector(j<Stumper> jVar, j<RegisteredDeviceHolder> jVar2, j<SiteConfigHolder> jVar3, j<SessionProviderHolder> jVar4) {
        this.stumperProvider = jVar;
        this.deviceHolderProvider = jVar2;
        this.siteConfigHolderProvider = jVar3;
        this.sessionProviderHolderProvider = jVar4;
    }

    public static bl0.b<GraphAuthorizationInterceptor> create(j<Stumper> jVar, j<RegisteredDeviceHolder> jVar2, j<SiteConfigHolder> jVar3, j<SessionProviderHolder> jVar4) {
        return new GraphAuthorizationInterceptor_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static void injectDeviceHolder(GraphAuthorizationInterceptor graphAuthorizationInterceptor, RegisteredDeviceHolder registeredDeviceHolder) {
        graphAuthorizationInterceptor.deviceHolder = registeredDeviceHolder;
    }

    public static void injectSessionProviderHolder(GraphAuthorizationInterceptor graphAuthorizationInterceptor, SessionProviderHolder sessionProviderHolder) {
        graphAuthorizationInterceptor.sessionProviderHolder = sessionProviderHolder;
    }

    public static void injectSiteConfigHolder(GraphAuthorizationInterceptor graphAuthorizationInterceptor, SiteConfigHolder siteConfigHolder) {
        graphAuthorizationInterceptor.siteConfigHolder = siteConfigHolder;
    }

    public static void injectStumper(GraphAuthorizationInterceptor graphAuthorizationInterceptor, Stumper stumper) {
        graphAuthorizationInterceptor.stumper = stumper;
    }

    public void injectMembers(GraphAuthorizationInterceptor graphAuthorizationInterceptor) {
        injectStumper(graphAuthorizationInterceptor, (Stumper) this.stumperProvider.get());
        injectDeviceHolder(graphAuthorizationInterceptor, (RegisteredDeviceHolder) this.deviceHolderProvider.get());
        injectSiteConfigHolder(graphAuthorizationInterceptor, (SiteConfigHolder) this.siteConfigHolderProvider.get());
        injectSessionProviderHolder(graphAuthorizationInterceptor, (SessionProviderHolder) this.sessionProviderHolderProvider.get());
    }
}
