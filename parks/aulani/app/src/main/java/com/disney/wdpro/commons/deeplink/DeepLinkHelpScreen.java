package com.disney.wdpro.commons.deeplink;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkHelpScreen;", "", "Lcom/disney/wdpro/commons/deeplink/DeepLink;", "(Ljava/lang/String;I)V", "CONTACT_US", "CONTACT_US_EMAIL", "CONTACT_US_ZENDESK", "CALL_DIALOG", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum DeepLinkHelpScreen implements DeepLink {
    CONTACT_US { // from class: com.disney.wdpro.commons.deeplink.DeepLinkHelpScreen.CONTACT_US
        private final String link = DeepLinkHelpScreen.CONTACT_US_ROOT;

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    CONTACT_US_EMAIL { // from class: com.disney.wdpro.commons.deeplink.DeepLinkHelpScreen.CONTACT_US_EMAIL
        private final String link = DeepLinkConstantsKt.child(DeepLinkHelpScreen.CONTACT_US_ROOT, "email");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    CONTACT_US_ZENDESK { // from class: com.disney.wdpro.commons.deeplink.DeepLinkHelpScreen.CONTACT_US_ZENDESK
        private final String link = DeepLinkConstantsKt.child(DeepLinkHelpScreen.CONTACT_US_ROOT, "zendesk");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    CALL_DIALOG { // from class: com.disney.wdpro.commons.deeplink.DeepLinkHelpScreen.CALL_DIALOG
        private final String link = DeepLinkHelpScreen.CALL_DIALOG_ROOT;

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    };

    private static final String CALL_DIALOG_ROOT = "call_dialog";
    private static final String CONTACT_US_ROOT = "contactus";
    public static final String FOUNDATION_PARAM = "foundation";
    public static final String PHONE_KEY = "phone";
    public static final String VARIANT_PARAM = "variant";

    /* synthetic */ DeepLinkHelpScreen(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
