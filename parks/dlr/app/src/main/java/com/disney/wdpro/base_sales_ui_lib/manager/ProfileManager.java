package com.disney.wdpro.base_sales_ui_lib.manager;

import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.ProfileGuestBody;
import com.disney.wdpro.service.model.UserIdentification;
import com.disney.wdpro.service.model.payment.PaymentAccountsResult;
import com.disney.wdpro.ticket_sales_base_lib.ResponseEvent;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface ProfileManager extends CacheContextModifier<ProfileManager> {

    public static abstract class ProfileBundledEvent<T> extends ResponseEvent<T> {
        private Profile profile;

        public Profile getProfile() {
            return this.profile;
        }

        public void setProfile(Profile profile) {
            this.profile = profile;
        }
    }

    public static abstract class ProfileUserIdBundledEvent<T> extends ProfileBundledEvent<T> {
        private UserIdentification userIdentification;

        public UserIdentification getUserIdentification() {
            return this.userIdentification;
        }

        public void setUserIdentification(UserIdentification userIdentification) {
            this.userIdentification = userIdentification;
        }
    }

    public static class UserIdProfileAndPaymentEvent extends ProfileUserIdBundledEvent<PaymentAccountsResult> {
    }

    @UIEvent
    UserIdProfileAndPaymentEvent fetchUserIdentificationProfileAndPaymentAccounts(String str, String str2);

    Profile getAggregatedProfile();

    String getResidentValidationEntryValue();

    void setResidentValidationEntryValue(String str);

    @UIEvent
    void updateProfile(String str, ProfileGuestBody profileGuestBody);
}
