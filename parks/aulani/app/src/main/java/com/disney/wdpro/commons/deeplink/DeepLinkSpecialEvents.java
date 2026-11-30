package com.disney.wdpro.commons.deeplink;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\tB\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkSpecialEvents;", "", "Lcom/disney/wdpro/commons/deeplink/DeepLink;", "(Ljava/lang/String;I)V", "SPECIAL_EVENTS", "BUY", "LINKING", "OVERVIEW", "VIEW", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum DeepLinkSpecialEvents implements DeepLink {
    SPECIAL_EVENTS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkSpecialEvents.SPECIAL_EVENTS
        private final String link = DeepLinkSpecialEvents.ROOT;

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    BUY { // from class: com.disney.wdpro.commons.deeplink.DeepLinkSpecialEvents.BUY
        private final String link = DeepLinkConstantsKt.child(DeepLinkSpecialEvents.ROOT, "buy");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    LINKING { // from class: com.disney.wdpro.commons.deeplink.DeepLinkSpecialEvents.LINKING
        private final String link = DeepLinkConstantsKt.child(DeepLinkSpecialEvents.ROOT, "linking");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    OVERVIEW { // from class: com.disney.wdpro.commons.deeplink.DeepLinkSpecialEvents.OVERVIEW
        private final String link = DeepLinkConstantsKt.child(DeepLinkSpecialEvents.ROOT, "overview");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    VIEW { // from class: com.disney.wdpro.commons.deeplink.DeepLinkSpecialEvents.VIEW
        private final String link = DeepLinkConstantsKt.child(DeepLinkSpecialEvents.ROOT, "view");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    };

    private static final String ROOT = "specialevents";

    /* synthetic */ DeepLinkSpecialEvents(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
