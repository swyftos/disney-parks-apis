package com.disney.wdpro.park;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.profile_ui.listeners.ProfileNavigationListener;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.authentication.UserMinimumProfileProvider;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class n4 {
    public static /* synthetic */ boolean a(ProfileNavigationListener profileNavigationListener, com.disney.wdpro.park.deeplink.s sVar, com.disney.wdpro.aligator.c cVar, NavigationEntry navigationEntry) {
        if (profileNavigationListener.onNavigate(cVar, navigationEntry)) {
            return true;
        }
        if (!(navigationEntry instanceof DeepLinkNavigationEntry)) {
            return false;
        }
        DeepLinkNavigationEntry deepLinkNavigationEntry = (DeepLinkNavigationEntry) navigationEntry;
        if (deepLinkNavigationEntry.h()) {
            return false;
        }
        Bundle bundleG = deepLinkNavigationEntry.g();
        if (bundleG == null) {
            bundleG = new Bundle();
        }
        bundleG.putBoolean(com.disney.wdpro.park.deeplink.b0.IS_DEEP_LINK, true);
        sVar.q(cVar.h(), new com.disney.wdpro.commons.deeplink.i((Uri) deepLinkNavigationEntry.getTarget(), bundleG));
        return true;
    }

    @Singleton
    com.disney.wdpro.httpclient.authentication.f b(Context context, com.disney.wdpro.httpclient.authentication.h hVar, com.disney.wdpro.httpclient.authentication.b bVar, com.disney.wdpro.httpclient.authentication.c cVar, y30.a aVar, com.disney.wdpro.httpclient.authentication.e eVar, UserMinimumProfileProvider userMinimumProfileProvider, com.disney.wdpro.httpclient.a aVar2) {
        return new com.disney.wdpro.httpclient.authentication.k(context, hVar, bVar, cVar, aVar, eVar, userMinimumProfileProvider, aVar2);
    }

    @Named("more_adapters")
    public com.disney.wdpro.commons.adapter.c<?, ?> c(ProfileManager profileManager, com.disney.wdpro.analytics.k kVar, yn.n nVar) {
        return new com.disney.wdpro.park.morescreen.adapters.delegates.c(profileManager, kVar, nVar);
    }

    @Singleton
    com.disney.wdpro.aligator.c.b d(Context context, final com.disney.wdpro.park.deeplink.s sVar, final ProfileNavigationListener profileNavigationListener) {
        return new com.disney.wdpro.aligator.c.b() { // from class: com.disney.wdpro.park.m4
            public final boolean onNavigate(com.disney.wdpro.aligator.c cVar, NavigationEntry navigationEntry) {
                return n4.a(profileNavigationListener, sVar, cVar, navigationEntry);
            }
        };
    }
}
