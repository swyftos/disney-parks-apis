package com.disney.wdpro.dlr.di;

import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.profile_ui.di.ProfileDeepLinkNavigationProvider;
import com.disney.wdpro.profile_ui.di.ProfileDeepLinkNavigationProviders;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import java.util.Map;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class s3 {
    @Singleton
    public com.disney.wdpro.commons.deeplink.a0 a(@ProfileDeepLinkNavigationProviders Map<Class<? extends ProfileDeepLinkNavigationProvider>, ProfileDeepLinkNavigationProvider> map) {
        return map.get(ProfileDeepLinkNavigationProvider.class);
    }

    @Singleton
    public ProfilePluginProvider b(u30.c cVar, Vendomatic vendomatic) {
        return new mn.b(cVar);
    }
}
