package com.disney.wdpro.commons.deeplink;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkMagicAccess;", "", "Lcom/disney/wdpro/commons/deeplink/DeepLink;", "(Ljava/lang/String;I)V", "MY_GENIE_DAY", "EXPEDITED_ACCESS_SELECTION", "EXPEDITED_ACCESS_LEGAL", "PARK_PASS_DETAIL", "NON_STANDARD_DETAIL", "FDS_SELECTION", "FDS_CANCEL", "REDEMPTION", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum DeepLinkMagicAccess implements DeepLink {
    MY_GENIE_DAY { // from class: com.disney.wdpro.commons.deeplink.DeepLinkMagicAccess.MY_GENIE_DAY
        private final String link = DeepLinkConstantsKt.child(DeepLinkMagicAccess.ROOT, "mygenieday");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    EXPEDITED_ACCESS_SELECTION { // from class: com.disney.wdpro.commons.deeplink.DeepLinkMagicAccess.EXPEDITED_ACCESS_SELECTION
        private final String link = DeepLinkConstantsKt.child(DeepLinkMagicAccess.ROOT, "expeditedaccess/selection");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    EXPEDITED_ACCESS_LEGAL { // from class: com.disney.wdpro.commons.deeplink.DeepLinkMagicAccess.EXPEDITED_ACCESS_LEGAL
        private final String link = DeepLinkConstantsKt.child(DeepLinkMagicAccess.ROOT, "expeditedaccess/legal");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    PARK_PASS_DETAIL { // from class: com.disney.wdpro.commons.deeplink.DeepLinkMagicAccess.PARK_PASS_DETAIL
        private final String link = DeepLinkConstantsKt.child(DeepLinkMagicAccess.ROOT, "parkpass/detail");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    NON_STANDARD_DETAIL { // from class: com.disney.wdpro.commons.deeplink.DeepLinkMagicAccess.NON_STANDARD_DETAIL
        private final String link = DeepLinkConstantsKt.child(DeepLinkMagicAccess.ROOT, "nonstandard/detail");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    FDS_SELECTION { // from class: com.disney.wdpro.commons.deeplink.DeepLinkMagicAccess.FDS_SELECTION
        private final String link = DeepLinkConstantsKt.child(DeepLinkMagicAccess.ROOT, "fds");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    FDS_CANCEL { // from class: com.disney.wdpro.commons.deeplink.DeepLinkMagicAccess.FDS_CANCEL
        private final String link = DeepLinkConstantsKt.child(DeepLinkMagicAccess.ROOT, "fds/cancel");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    REDEMPTION { // from class: com.disney.wdpro.commons.deeplink.DeepLinkMagicAccess.REDEMPTION
        private final String link = DeepLinkConstantsKt.child(DeepLinkMagicAccess.ROOT, "redeem");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    };

    public static final String AVAIL_TIME_KEY = "availTime";
    public static final String COMPLETION_DEEP_LINK_KEY = "completionDeepLink";
    public static final String ENTITLEMENT_IDS_KEY = "entitlementIds";
    public static final String FACILITY_ID_KEY = "facilityId";
    public static final String ID_KEY = "id";
    public static final String PRODUCT_ID_KEY = "productId";
    public static final String RETURN_DATE_TIME_KEY = "returnDateTime";
    private static final String ROOT = "magicaccess";
    public static final String SCREEN_TYPE_KEY = "screenType";
    public static final String SHOW_CLOSE_ICON_KEY = "showCloseIcon";
    public static final String TAB_KEY = "tab";

    /* synthetic */ DeepLinkMagicAccess(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
