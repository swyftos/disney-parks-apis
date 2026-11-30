package com.disney.wdpro.commercecheckout.ui.managers;

import com.disney.wdpro.bookingservices.SettablePersonName;
import com.disney.wdpro.commercecheckout.ui.PaymentWidgetConfigHelper;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.business.PaymentApiClient;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.Profile;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes35.dex */
public class ProfileManagerImpl implements ProfileManager {
    private final AuthenticationManager authenticationManager;
    private final PaymentApiClient paymentApiClient;
    private PaymentWidgetConfigHelper paymentWidgetConfigHelper;
    private final com.disney.wdpro.profile_ui.manager.ProfileManager profileManager;
    private final UserApiClient userApiClient;
    private boolean userApiClientForceRefresh = true;
    private boolean paymentApiClientForceRefresh = true;

    @Inject
    public ProfileManagerImpl(UserApiClient userApiClient, PaymentApiClient paymentApiClient, com.disney.wdpro.profile_ui.manager.ProfileManager profileManager, AuthenticationManager authenticationManager) {
        this.userApiClient = userApiClient;
        this.paymentApiClient = paymentApiClient;
        this.profileManager = profileManager;
        this.authenticationManager = authenticationManager;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.ProfileManager
    public ProfileManager.UserIdProfileAndPaymentEvent fetchUserIdentificationProfileAndPaymentAccounts(String str, String str2) {
        ProfileManager.UserIdProfileAndPaymentEvent userIdProfileAndPaymentEvent = new ProfileManager.UserIdProfileAndPaymentEvent();
        try {
            userIdProfileAndPaymentEvent.setUserIdentification((this.userApiClientForceRefresh ? (UserApiClient) this.userApiClient.noCache() : this.userApiClient).getUserIds(str));
            if (!this.paymentWidgetConfigHelper.isAppWidgetEnabled()) {
                userIdProfileAndPaymentEvent.setPaymentAccountList((this.paymentApiClientForceRefresh ? (PaymentApiClient) this.paymentApiClient.noCache() : this.paymentApiClient).getPaymentAccounts(str, str2).getPaymentAccounts());
                this.paymentApiClientForceRefresh = false;
            }
            userIdProfileAndPaymentEvent.setResult(getAggregatedProfile());
            this.userApiClientForceRefresh = false;
            return userIdProfileAndPaymentEvent;
        } catch (Exception e) {
            userIdProfileAndPaymentEvent.setException(e);
            return userIdProfileAndPaymentEvent;
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.ProfileManager
    public Profile getAggregatedProfile() {
        Profile aggregatedProfile;
        try {
            aggregatedProfile = this.profileManager.getAggregatedProfile();
        } catch (Exception e) {
            e.getMessage();
            aggregatedProfile = null;
        }
        if (aggregatedProfile == null || !SettablePersonName.isProperName(aggregatedProfile.getName())) {
            throw new IllegalStateException("Profile should have a name.");
        }
        return aggregatedProfile;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.ProfileManager
    public void setPaymentWidgetConfigHelper(PaymentWidgetConfigHelper paymentWidgetConfigHelper) {
        this.paymentWidgetConfigHelper = paymentWidgetConfigHelper;
    }

    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public ProfileManager m77noCache() {
        throw new UnsupportedOperationException("Should be handled by proxy");
    }

    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public ProfileManager m78preload() {
        throw new UnsupportedOperationException("Should be handled by proxy");
    }
}
