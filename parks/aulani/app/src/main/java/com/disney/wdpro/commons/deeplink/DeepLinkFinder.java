package com.disney.wdpro.commons.deeplink;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.commons.navigation.BackNavigationIdentifierConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\u0001\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u0016B\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkFinder;", "", "Lcom/disney/wdpro/commons/deeplink/DeepLink;", "(Ljava/lang/String;I)V", "FINDER", "HOME", "SEARCH", "MY_PLANS", "ADD_PLAN", "DIRECTIONS", "HELP", "PRIVACY", "DETAIL", "NBE", "LINK_TO_ACCOUNT", "MOBILE_DEVICE_NOTIFICATIONS", "VIEW_MENU", "DASHBOARD", "FINDER_PATH", "HOME_PATH", "MORE_SCREEN", "CHECK_LIST", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum DeepLinkFinder implements DeepLink {
    FINDER { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFinder.FINDER
        private final String link = DeepLinkFinder.ROOT;

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    HOME { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFinder.HOME
        private final String link = "home";

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    SEARCH { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFinder.SEARCH
        private final String link = "search";

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    MY_PLANS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFinder.MY_PLANS
        private final String link = DeepLinkConstantsKt.child(DeepLinkFinder.ROOT, "myplans");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    ADD_PLAN { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFinder.ADD_PLAN
        private final String link = DeepLinkConstantsKt.child(DeepLinkFinder.ROOT, "addplan");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    DIRECTIONS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFinder.DIRECTIONS
        private final String link = DeepLinkConstantsKt.child(DeepLinkFinder.ROOT, "directions");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    HELP { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFinder.HELP
        private final String link = DeepLinkConstantsKt.child(DeepLinkFinder.ROOT, "help");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    PRIVACY { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFinder.PRIVACY
        private final String link = DeepLinkConstantsKt.child(DeepLinkFinder.ROOT, "privacy");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    DETAIL { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFinder.DETAIL
        private final String link = DeepLinkConstantsKt.child(DeepLinkFinder.ROOT, "detail");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    NBE { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFinder.NBE
        private final String link = DeepLinkConstantsKt.child(DeepLinkFinder.ROOT, "nbe");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    LINK_TO_ACCOUNT { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFinder.LINK_TO_ACCOUNT
        private final String link = DeepLinkConstantsKt.child(DeepLinkFinder.ROOT, "linktoaccount");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    MOBILE_DEVICE_NOTIFICATIONS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFinder.MOBILE_DEVICE_NOTIFICATIONS
        private final String link = DeepLinkConstantsKt.child(DeepLinkFinder.ROOT, "mobiledevicenotifications");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    VIEW_MENU { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFinder.VIEW_MENU
        private final String link = DeepLinkConstantsKt.child(DeepLinkFinder.ROOT, BackNavigationIdentifierConstants.VIEW_MENU);

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    DASHBOARD { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFinder.DASHBOARD
        private final String link = "homescreen";

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    FINDER_PATH { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFinder.FINDER_PATH
        private final String link = DeepLinkFinder.ROOT;

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    HOME_PATH { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFinder.HOME_PATH
        private final String link = "home";

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    MORE_SCREEN { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFinder.MORE_SCREEN
        private final String link = "menu";

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    CHECK_LIST { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFinder.CHECK_LIST
        private final String link = "checklist";

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    };

    public static final String FACILITY_ID = "facilityId";
    public static final String FILTER_ID_PARAMETER = "filter-ids";
    public static final String FILTER_NAME_PARAMETER = "filter-names";
    public static final String FINDER_LIST_RESULT_STYLE = "list";
    public static final String HOME_SECTION_PARAMETER = "section";
    public static final String LOCATION_PARAMETER = "location";
    public static final String PARAM_CONTEXT = "context";
    public static final String PARAM_ENTITLEMENT_ID = "entitlementId";
    public static final String PARAM_ENTITLEMENT_ID_ENITIY_TYPE = "entitlementIdEntityType";
    public static final String PARAM_ID = "id";
    public static final String PARAM_LINK_CAMERA = "camera";
    public static final String PARAM_LINK_MANUAL_ENTRY = "manual_entry";
    public static final String PARAM_LINK_SCAN = "scan";
    public static final String PARAM_TAB = "tab";
    public static final String PARAM_VID = "vid";
    public static final String RESULT_STYLE_PARAMETER = "resultStyle";
    private static final String ROOT = "finder";
    public static final String SEARCH_TERM_PARAMETER = "term";

    /* synthetic */ DeepLinkFinder(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
