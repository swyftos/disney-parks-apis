package com.disney.wdpro.commons.deeplink;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkHKDLReservation;", "", "Lcom/disney/wdpro/commons/deeplink/DeepLink;", "(Ljava/lang/String;I)V", "HKDL_RESERVATION_MAIN", "HKDL_RESERVATION_PARK_VISIT", "HKDL_RESERVATION_DINING", "HKDL_RESERVATION_STANDBY_PASS", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum DeepLinkHKDLReservation implements DeepLink {
    HKDL_RESERVATION_MAIN { // from class: com.disney.wdpro.commons.deeplink.DeepLinkHKDLReservation.HKDL_RESERVATION_MAIN
        private final String link = DeepLinkConstantsKt.child(DeepLinkHKDLReservation.ROOT, "main");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    HKDL_RESERVATION_PARK_VISIT { // from class: com.disney.wdpro.commons.deeplink.DeepLinkHKDLReservation.HKDL_RESERVATION_PARK_VISIT
        private final String link = DeepLinkConstantsKt.child(DeepLinkHKDLReservation.ROOT, "parkvisit");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    HKDL_RESERVATION_DINING { // from class: com.disney.wdpro.commons.deeplink.DeepLinkHKDLReservation.HKDL_RESERVATION_DINING
        private final String link = DeepLinkConstantsKt.child(DeepLinkHKDLReservation.ROOT, DeepLinkConstants.DINING_AUTHORITY);

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    HKDL_RESERVATION_STANDBY_PASS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkHKDLReservation.HKDL_RESERVATION_STANDBY_PASS
        private final String link = DeepLinkConstantsKt.child(DeepLinkHKDLReservation.ROOT, "standbypass");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    };

    private static final String ROOT = "reservation";

    /* synthetic */ DeepLinkHKDLReservation(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
