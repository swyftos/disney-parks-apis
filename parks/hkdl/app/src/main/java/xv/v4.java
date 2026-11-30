package xv;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.hkdlprofile.HKDLProfileConfiguration;
import com.disney.hkdlprofile.LightBoxNavigationEntry;
import com.disney.hkdlprofile.listeners.HKDLProfileNavigationListener;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.deeplink.DeepLinkData;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.DisneyAccountManager;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import com.disney.wdpro.profile_ui.model.adapter_items.LinkMembershipItem;
import com.disney.wdpro.service.authentication.UserMinimumProfileProvider;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class v4 {

    class a implements ProfilePluginProvider {
        private ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider;

        a() {
        }

        public Intent getLinkAnnualPassIntent(Context context) {
            return null;
        }

        public Intent getLinkMainEntrancePassIntent(Context context) {
            return null;
        }

        public LinkMembershipItem getLinkMembershipItem() {
            return null;
        }

        public NavigationEntry<?> getMagicBandsNavigationEntry(Context context) {
            return null;
        }

        public Intent getResetPinIntent(Context context) {
            return null;
        }

        public Intent getShowQRIntent(Context context) {
            return null;
        }

        public NavigationEntry getSignInCancelNavigationEntry(Context context) {
            if (this.profileNavEntriesBuilderProvider == null) {
                this.profileNavEntriesBuilderProvider = context.getApplicationContext().getProfileUiComponent().getProfileConfiguration().getProfileNavEntriesBuilderProvider();
            }
            return this.profileNavEntriesBuilderProvider.getNavigationEntryForProfileLanding(context, (NavigationEntry) null).n().build();
        }
    }

    public static /* synthetic */ boolean a(ew.d dVar, HKDLProfileNavigationListener hKDLProfileNavigationListener, v10.s sVar, com.disney.wdpro.aligator.c cVar, NavigationEntry navigationEntry) {
        if ((cVar.h() instanceof com.disney.wdpro.commons.d) && (navigationEntry instanceof LightBoxNavigationEntry)) {
            dVar.e(((com.disney.wdpro.commons.d) cVar.h()).getStickyListenerId());
        }
        if (hKDLProfileNavigationListener.onNavigate(cVar, navigationEntry)) {
            return true;
        }
        if (!(navigationEntry instanceof DeepLinkNavigationEntry)) {
            return false;
        }
        DeepLinkNavigationEntry deepLinkNavigationEntry = (DeepLinkNavigationEntry) navigationEntry;
        if (deepLinkNavigationEntry.i()) {
            return false;
        }
        Bundle bundleH = deepLinkNavigationEntry.h();
        if (bundleH == null) {
            bundleH = new Bundle();
        }
        bundleH.putBoolean("is_deep_link_flag", true);
        sVar.q(cVar.h(), new DeepLinkData(deepLinkNavigationEntry.getTarget(), bundleH));
        return true;
    }

    @Singleton
    AuthenticationManager b(Context context, DisneyAccountManager disneyAccountManager, AuthEnvironment authEnvironment, AuthenticationApiClient authenticationApiClient, g20.a aVar, AuthenticationDataProvider authenticationDataProvider, HKDLProfileConfiguration hKDLProfileConfiguration, UserMinimumProfileProvider userMinimumProfileProvider, com.disney.wdpro.httpclient.a aVar2) {
        return new hw.b(context, disneyAccountManager, authEnvironment, authenticationApiClient, aVar, authenticationDataProvider, hKDLProfileConfiguration, userMinimumProfileProvider, aVar2);
    }

    @Singleton
    public d5 c(Context context, HKDLProfileConfiguration hKDLProfileConfiguration) {
        return new d5(context, hKDLProfileConfiguration);
    }

    @Named("more_adapters")
    public com.disney.wdpro.commons.adapter.c<?, ?> d(ProfileManager profileManager, qm.j jVar, js.o oVar) {
        return new r20.c(profileManager, jVar, oVar);
    }

    @Singleton
    public com.disney.wdpro.commons.deeplink.x e(d5 d5Var) {
        return d5Var;
    }

    @Singleton
    protected ProfilePluginProvider f() {
        return new a();
    }

    @Singleton
    com.disney.wdpro.aligator.c.b g(final v10.s sVar, final ew.d dVar, final HKDLProfileNavigationListener hKDLProfileNavigationListener) {
        return new com.disney.wdpro.aligator.c.b() { // from class: xv.u4
            @Override // com.disney.wdpro.aligator.c.b
            public final boolean onNavigate(com.disney.wdpro.aligator.c cVar, NavigationEntry navigationEntry) {
                return v4.a(dVar, hKDLProfileNavigationListener, sVar, cVar, navigationEntry);
            }
        };
    }
}
