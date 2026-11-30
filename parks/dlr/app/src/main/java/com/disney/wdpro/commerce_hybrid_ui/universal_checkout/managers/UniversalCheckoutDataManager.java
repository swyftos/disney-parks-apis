package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers;

import android.app.Activity;
import android.content.Context;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.Profile;
import java.util.EnumSet;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public interface UniversalCheckoutDataManager {

    public static class ItineraryEvent extends t {
    }

    public static class JwtTokenResponseEvent extends t<Void> {
        private String jwtToken;

        public String getJwtToken() {
            return this.jwtToken;
        }

        public void setJwtToken(String str) {
            this.jwtToken = str;
        }
    }

    public static class ProfileEvent extends t<Profile> {
    }

    public static class UserAffiliationsResponseEvent extends t<EnumSet<Affiliations.Affiliation.AffiliationType>> {
    }

    @UIEvent
    JwtTokenResponseEvent fetchJwtToken();

    @UIEvent
    ProfileEvent fetchProfile();

    String getCompletionDeepLink();

    String getJwt();

    Activity getMainActivity();

    @UIEvent
    UserAffiliationsResponseEvent getUserAffiliations();

    boolean hasRequestedForSecondaryLogin();

    @UIEvent
    ItineraryEvent invalidateItineraryServicesCache();

    boolean isContentBundleSyncing();

    boolean isLowTrustAllowed();

    boolean isReloadUC();

    void setCompletionDeepLink(String str);

    void setHasRequestedForSecondaryLogin(boolean z);

    void setJwt(String str);

    void setLowTrustAllowed(boolean z);

    void setMainActivity(Activity activity);

    void setReloadUC(boolean z);

    void startContentBundleDownloadProcessForUCBundle(Context context);
}
