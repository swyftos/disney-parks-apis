package com.disney.wdpro.commons.deeplink;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\nB\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkResortHybrid;", "", "Lcom/disney/wdpro/commons/deeplink/DeepLink;", "(Ljava/lang/String;I)V", "CLAIM", "SUMMARY_LIST", "RESERVATION_DETAILS", "OLCI", "OLCO", "CHARGE_BARCODE", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum DeepLinkResortHybrid implements DeepLink {
    CLAIM { // from class: com.disney.wdpro.commons.deeplink.DeepLinkResortHybrid.CLAIM
        private final String link = DeepLinkConstantsKt.child(DeepLinkResortHybrid.ROOT, "claim");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    SUMMARY_LIST { // from class: com.disney.wdpro.commons.deeplink.DeepLinkResortHybrid.SUMMARY_LIST
        private final String link = DeepLinkConstantsKt.child(DeepLinkResortHybrid.ROOT, "summaryList");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    RESERVATION_DETAILS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkResortHybrid.RESERVATION_DETAILS
        private final String link = DeepLinkConstantsKt.child(DeepLinkResortHybrid.ROOT, "reservationDetails");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    OLCI { // from class: com.disney.wdpro.commons.deeplink.DeepLinkResortHybrid.OLCI
        private final String link = DeepLinkConstantsKt.child(DeepLinkResortHybrid.ROOT, "olci");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    OLCO { // from class: com.disney.wdpro.commons.deeplink.DeepLinkResortHybrid.OLCO
        private final String link = DeepLinkConstantsKt.child(DeepLinkResortHybrid.ROOT, "olco");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    CHARGE_BARCODE { // from class: com.disney.wdpro.commons.deeplink.DeepLinkResortHybrid.CHARGE_BARCODE
        private final String link = DeepLinkConstantsKt.child(DeepLinkResortHybrid.ROOT, "chargeBarcode");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    };

    public static final String HOTEL_CODE = "hotelCode";
    public static final String ID_CONTEXT = "idContext";
    public static final String ID_TYPE = "idType";
    public static final String MODE = "mode";
    public static final String RESERVATION_ID = "reservationId";
    public static final String RESERVATION_NUMBER = "reservationNumber";
    private static final String ROOT = "resort";
    public static final String TYPE = "type";

    /* synthetic */ DeepLinkResortHybrid(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
