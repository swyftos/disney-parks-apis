package com.disney.wdpro.commons.deeplink;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkFastPass;", "", "Lcom/disney/wdpro/commons/deeplink/DeepLink;", "(Ljava/lang/String;I)V", "FASTPASS", "STDFP", "NSTDFP", "AVAILABILITY_LIST", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum DeepLinkFastPass implements DeepLink {
    FASTPASS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFastPass.FASTPASS
        private final String link = "fastpass";

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    STDFP { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFastPass.STDFP
        private final String link = DeepLinkConstantsKt.child("fastpass", "stdfp");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    NSTDFP { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFastPass.NSTDFP
        private final String link = DeepLinkConstantsKt.child("fastpass", "nstdfp");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    AVAILABILITY_LIST { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFastPass.AVAILABILITY_LIST
        private final String link = DeepLinkConstantsKt.child("fastpass", "facilities_list");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    };

    public static final String DETAIL = "detail";
    public static final String END_DATE = "endDate";
    public static final String ENTITLEMENT_ID = "entitlementId";
    public static final String FACILITY_ID = "facilityId";
    private static final String ROOT = "fastpass";
    public static final String START_DATE = "startDate";

    /* synthetic */ DeepLinkFastPass(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
