package com.disney.wdpro.commons.deeplink;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkDining;", "", "Lcom/disney/wdpro/commons/deeplink/DeepLink;", "(Ljava/lang/String;I)V", "DINING", "RESERVE", "LINK", "ITINERARY", "MAP_VIEW", "RESTAURANT_LIST", "RESTAURANT_MENU", "MOBILE_FOOD_ORDERS", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum DeepLinkDining implements DeepLink {
    DINING { // from class: com.disney.wdpro.commons.deeplink.DeepLinkDining.DINING
        private final String link = "dining";

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    RESERVE { // from class: com.disney.wdpro.commons.deeplink.DeepLinkDining.RESERVE
        private final String link = DeepLinkConstantsKt.child("dining", "reserve");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    LINK { // from class: com.disney.wdpro.commons.deeplink.DeepLinkDining.LINK
        private final String link = DeepLinkConstantsKt.child("dining", "link");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    ITINERARY { // from class: com.disney.wdpro.commons.deeplink.DeepLinkDining.ITINERARY
        private final String link = DeepLinkConstantsKt.child("dining", "itinerary");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    MAP_VIEW { // from class: com.disney.wdpro.commons.deeplink.DeepLinkDining.MAP_VIEW
        private final String link = DeepLinkConstantsKt.child("dining", "Map_View");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    RESTAURANT_LIST { // from class: com.disney.wdpro.commons.deeplink.DeepLinkDining.RESTAURANT_LIST
        private final String link = DeepLinkConstantsKt.child("dining", DeepLinkConstants.DINING_PATH_ORDER_FOOD);

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    RESTAURANT_MENU { // from class: com.disney.wdpro.commons.deeplink.DeepLinkDining.RESTAURANT_MENU
        private final String link = DeepLinkConstantsKt.child("dining", "menu");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    MOBILE_FOOD_ORDERS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkDining.MOBILE_FOOD_ORDERS
        private final String link = DeepLinkConstantsKt.child("dining", "mobileorders");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    };

    public static final String DINING_RESERVE_TELEPHONE_PARAM = "tel";
    private static final String ROOT = "dining";

    /* synthetic */ DeepLinkDining(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
