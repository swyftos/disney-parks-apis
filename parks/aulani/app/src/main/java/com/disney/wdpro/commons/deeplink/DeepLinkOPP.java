package com.disney.wdpro.commons.deeplink;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\rB\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkOPP;", "", "Lcom/disney/wdpro/commons/deeplink/DeepLink;", "(Ljava/lang/String;I)V", DeepLinkOPP.ROOT, "OPP_MOBILE_FOOD_ORDERS", "OPP_ORDER_DETAIL", "OPP_MAP_VIEW", "OPP_RESTAURANT_LIST", "OPP_FINDER_RESTAURANT_DETAIL", "OPP_RESTAURANT_ATW", "OPP_MOBILE_RESTAURANT_DETAIL", "OPP_FREEZE_ATW", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum DeepLinkOPP implements DeepLink {
    OPP { // from class: com.disney.wdpro.commons.deeplink.DeepLinkOPP.OPP
        private final String link = DeepLinkOPP.ROOT;

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    OPP_MOBILE_FOOD_ORDERS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkOPP.OPP_MOBILE_FOOD_ORDERS
        private final String link = DeepLinkConstantsKt.child(DeepLinkOPP.ROOT, "Orders_Page");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    OPP_ORDER_DETAIL { // from class: com.disney.wdpro.commons.deeplink.DeepLinkOPP.OPP_ORDER_DETAIL
        private final String link = DeepLinkConstantsKt.child(DeepLinkOPP.ROOT, "Order_Detail_Page");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    OPP_MAP_VIEW { // from class: com.disney.wdpro.commons.deeplink.DeepLinkOPP.OPP_MAP_VIEW
        private final String link = DeepLinkConstantsKt.child(DeepLinkOPP.ROOT, "Map_View");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    OPP_RESTAURANT_LIST { // from class: com.disney.wdpro.commons.deeplink.DeepLinkOPP.OPP_RESTAURANT_LIST
        private final String link = DeepLinkConstantsKt.child(DeepLinkOPP.ROOT, DeepLinkConstants.DINING_PATH_ORDER_FOOD);

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    OPP_FINDER_RESTAURANT_DETAIL { // from class: com.disney.wdpro.commons.deeplink.DeepLinkOPP.OPP_FINDER_RESTAURANT_DETAIL
        private final String link = DeepLinkConstantsKt.child(DeepLinkOPP.ROOT, "Detail_Page");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    OPP_RESTAURANT_ATW { // from class: com.disney.wdpro.commons.deeplink.DeepLinkOPP.OPP_RESTAURANT_ATW
        private final String link = DeepLinkConstantsKt.child(DeepLinkOPP.ROOT, "Choose_Arrival_Window");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    OPP_MOBILE_RESTAURANT_DETAIL { // from class: com.disney.wdpro.commons.deeplink.DeepLinkOPP.OPP_MOBILE_RESTAURANT_DETAIL
        private final String link = DeepLinkConstantsKt.child(DeepLinkOPP.ROOT, "Mobile_Order_RestaurantDetails");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    OPP_FREEZE_ATW { // from class: com.disney.wdpro.commons.deeplink.DeepLinkOPP.OPP_FREEZE_ATW
        private final String link = DeepLinkConstantsKt.child(DeepLinkOPP.ROOT, "Freeze_Arrival_Window");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    };

    public static final String COMPLETION_DEEP_LINK = "completionDeepLink";
    public static final String FACILITY_ID_KEY = "facilityId";
    public static final String IM_HERE_TAP_KEY = "imHereTap";
    public static final String OFFER_ID_KEY = "offerId";
    public static final String ORDER_UUID_KEY = "orderUUID";
    public static final String QR_CODE_KEY = "isQRCode";
    private static final String ROOT = "OPP";

    /* synthetic */ DeepLinkOPP(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
