package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.family_and_friends_ui.di.FriendsDeepLinkNavigationProvider;
import com.disney.wdpro.profile_ui.di.ProfileDeepLinkNavigationProvider;
import com.disney.wdpro.profile_ui.di.ProfileDeepLinkNavigationProviders;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import java.util.Map;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes32.dex */
public class w9 {
    @Singleton
    public com.disney.wdpro.commons.deeplink.c0 a(@ProfileDeepLinkNavigationProviders Map<Class<? extends ProfileDeepLinkNavigationProvider>, ProfileDeepLinkNavigationProvider> map) {
        return map.get(FriendsDeepLinkNavigationProvider.class);
    }

    @Singleton
    public ProfilePluginProvider b(i40.c cVar, Vendomatic vendomatic) {
        return new com.disney.wdpro.android.mdx.profile.manager.a(cVar, vendomatic);
    }
}
