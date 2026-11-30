package com.disney.wdpro.base_sales_ui_lib.manager;

import com.disney.wdpro.service.business.PaymentApiClient;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.ProfileGuestBody;
import com.disney.wdpro.service.model.UserIdentification;
import com.disney.wdpro.service.model.payment.PaymentAccountsResult;
import com.disney.wdpro.ticket_sales_base_lib.business.SettablePersonName;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class ProfileManagerImpl implements ProfileManager {
    private com.disney.wdpro.profile_ui.manager.ProfileManager originalProfileManager;
    private final PaymentApiClient paymentApiClient;
    private String residentValidationEntryValue;
    private final UserApiClient userApiClient;

    @Inject
    public ProfileManagerImpl(UserApiClient userApiClient, PaymentApiClient paymentApiClient, com.disney.wdpro.profile_ui.manager.ProfileManager profileManager) {
        this.userApiClient = userApiClient;
        this.paymentApiClient = paymentApiClient;
        this.originalProfileManager = profileManager;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ProfileManager
    public ProfileManager.UserIdProfileAndPaymentEvent fetchUserIdentificationProfileAndPaymentAccounts(String str, String str2) {
        ProfileManager.UserIdProfileAndPaymentEvent userIdProfileAndPaymentEvent = new ProfileManager.UserIdProfileAndPaymentEvent();
        try {
            Profile aggregatedProfile = getAggregatedProfile();
            PaymentAccountsResult paymentAccounts = this.paymentApiClient.getPaymentAccounts(str, str2);
            UserIdentification userIds = this.userApiClient.getUserIds(str);
            userIdProfileAndPaymentEvent.setProfile(aggregatedProfile);
            userIdProfileAndPaymentEvent.setUserIdentification(userIds);
            userIdProfileAndPaymentEvent.setResult(paymentAccounts);
            return userIdProfileAndPaymentEvent;
        } catch (Exception e) {
            userIdProfileAndPaymentEvent.setException(e);
            return userIdProfileAndPaymentEvent;
        }
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ProfileManager
    public Profile getAggregatedProfile() {
        Profile aggregatedProfile;
        try {
            aggregatedProfile = this.originalProfileManager.getAggregatedProfile();
        } catch (Exception e) {
            e.getMessage();
            aggregatedProfile = null;
        }
        if (aggregatedProfile == null || !SettablePersonName.isProperName(aggregatedProfile.getName())) {
            throw new IllegalStateException("Profile should have a name.");
        }
        return aggregatedProfile;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ProfileManager
    public String getResidentValidationEntryValue() {
        return this.residentValidationEntryValue;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ProfileManager
    public void setResidentValidationEntryValue(String str) {
        this.residentValidationEntryValue = str;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ProfileManager
    public void updateProfile(String str, ProfileGuestBody profileGuestBody) {
        try {
            this.userApiClient.updateProfile(str, profileGuestBody);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public ProfileManager m243noCache() {
        throw new UnsupportedOperationException("Should be handled by proxy");
    }

    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public ProfileManager m244preload() {
        throw new UnsupportedOperationException("Should be handled by proxy");
    }
}
