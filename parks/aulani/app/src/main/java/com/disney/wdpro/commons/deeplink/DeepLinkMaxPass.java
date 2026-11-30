package com.disney.wdpro.commons.deeplink;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\tB\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkMaxPass;", "", "Lcom/disney/wdpro/commons/deeplink/DeepLink;", "(Ljava/lang/String;I)V", "MAXPASS", "STDFP", "NSTDFP", "STDFP_REDEEM", "NSTDFP_REEDEM", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum DeepLinkMaxPass implements DeepLink {
    MAXPASS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkMaxPass.MAXPASS
        private final String link = DeepLinkMaxPass.ROOT;

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    STDFP { // from class: com.disney.wdpro.commons.deeplink.DeepLinkMaxPass.STDFP
        private final String link = DeepLinkConstantsKt.child(DeepLinkMaxPass.ROOT, "stdfp");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    NSTDFP { // from class: com.disney.wdpro.commons.deeplink.DeepLinkMaxPass.NSTDFP
        private final String link = DeepLinkConstantsKt.child(DeepLinkMaxPass.ROOT, "nstdfp");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    STDFP_REDEEM { // from class: com.disney.wdpro.commons.deeplink.DeepLinkMaxPass.STDFP_REDEEM
        private final String link = DeepLinkConstantsKt.child(DeepLinkMaxPass.ROOT, "stdfp_redeem");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    NSTDFP_REEDEM { // from class: com.disney.wdpro.commons.deeplink.DeepLinkMaxPass.NSTDFP_REEDEM
        private final String link = DeepLinkConstantsKt.child(DeepLinkMaxPass.ROOT, "nstdfp_redeem");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    };

    private static final String ROOT = "maxpass";

    /* synthetic */ DeepLinkMaxPass(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
