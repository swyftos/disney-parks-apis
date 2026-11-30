package com.disney.wdpro.commons.deeplink;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\u0001\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u0016B\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkProfile;", "", "Lcom/disney/wdpro/commons/deeplink/DeepLink;", "(Ljava/lang/String;I)V", "LOGIN", "ROOT_CREATE_ACCOUNT", "CREATE_ACCOUNT", "ROOT_REGISTRATION", NewRelicUtils.REGISTRATION, "ROOT_MY_ACCOUNT", "MY_ACCOUNT", "PASSWORD_RESET", "RESET_PASSWORD", "PERSONAL_INFO", "MEMBERSHIPS_AND_PASSES", "ACCOUNT_SETTINGS", "CONTACT_INFORMATION", "COMMUNICATION_PREFERENCES", "MOBILE_DEVICE_NOTIFICATIONS", "PAYMENT_METHOD", "MAGICBANDS_AND_CARDS", "AVATAR_SELECTION", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum DeepLinkProfile implements DeepLink {
    LOGIN { // from class: com.disney.wdpro.commons.deeplink.DeepLinkProfile.LOGIN
        private final String link = DeepLinkConstantsKt.child("profile", "signin");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    ROOT_CREATE_ACCOUNT { // from class: com.disney.wdpro.commons.deeplink.DeepLinkProfile.ROOT_CREATE_ACCOUNT
        private final String link = "createaccount";

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    CREATE_ACCOUNT { // from class: com.disney.wdpro.commons.deeplink.DeepLinkProfile.CREATE_ACCOUNT
        private final String link = DeepLinkConstantsKt.child("profile", "createaccount");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    ROOT_REGISTRATION { // from class: com.disney.wdpro.commons.deeplink.DeepLinkProfile.ROOT_REGISTRATION
        private final String link = "registration";

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    REGISTRATION { // from class: com.disney.wdpro.commons.deeplink.DeepLinkProfile.REGISTRATION
        private final String link = DeepLinkConstantsKt.child("profile", "registration");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    ROOT_MY_ACCOUNT { // from class: com.disney.wdpro.commons.deeplink.DeepLinkProfile.ROOT_MY_ACCOUNT
        private final String link = "myaccount";

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    MY_ACCOUNT { // from class: com.disney.wdpro.commons.deeplink.DeepLinkProfile.MY_ACCOUNT
        private final String link = DeepLinkConstantsKt.child("profile", "myaccount");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    PASSWORD_RESET { // from class: com.disney.wdpro.commons.deeplink.DeepLinkProfile.PASSWORD_RESET
        private final String link = DeepLinkConstantsKt.child("profile", "passwordreset");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    RESET_PASSWORD { // from class: com.disney.wdpro.commons.deeplink.DeepLinkProfile.RESET_PASSWORD
        private final String link = DeepLinkConstantsKt.child("profile", "resetpassword");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    PERSONAL_INFO { // from class: com.disney.wdpro.commons.deeplink.DeepLinkProfile.PERSONAL_INFO
        private final String link = DeepLinkConstantsKt.child("profile", "personalinfo");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    MEMBERSHIPS_AND_PASSES { // from class: com.disney.wdpro.commons.deeplink.DeepLinkProfile.MEMBERSHIPS_AND_PASSES
        private final String link = DeepLinkConstantsKt.child("profile", "membershipsandpasses");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    ACCOUNT_SETTINGS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkProfile.ACCOUNT_SETTINGS
        private final String link = DeepLinkConstantsKt.child("profile", "accountsettings");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    CONTACT_INFORMATION { // from class: com.disney.wdpro.commons.deeplink.DeepLinkProfile.CONTACT_INFORMATION
        private final String link = DeepLinkConstantsKt.child("profile", "contactinformation");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    COMMUNICATION_PREFERENCES { // from class: com.disney.wdpro.commons.deeplink.DeepLinkProfile.COMMUNICATION_PREFERENCES
        private final String link = DeepLinkConstantsKt.child("profile", "communicationpreferences");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    MOBILE_DEVICE_NOTIFICATIONS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkProfile.MOBILE_DEVICE_NOTIFICATIONS
        private final String link = DeepLinkConstantsKt.child("profile", "mobiledevicenotifications");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    PAYMENT_METHOD { // from class: com.disney.wdpro.commons.deeplink.DeepLinkProfile.PAYMENT_METHOD
        private final String link = DeepLinkConstantsKt.child("profile", "paymentmethod");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    MAGICBANDS_AND_CARDS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkProfile.MAGICBANDS_AND_CARDS
        private final String link = DeepLinkConstantsKt.child("profile", "magicbandsandcards");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    AVATAR_SELECTION { // from class: com.disney.wdpro.commons.deeplink.DeepLinkProfile.AVATAR_SELECTION
        private final String link = DeepLinkConstantsKt.child("profile", "avatarselection");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    };

    private static final String ROOT = "profile";

    /* synthetic */ DeepLinkProfile(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
