package com.disney.wdpro.commons.deeplink;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\nB\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkParkHours;", "", "Lcom/disney/wdpro/commons/deeplink/DeepLink;", "(Ljava/lang/String;I)V", "PARKHOURS", "SHOWTIMES", "ANNUAL_PASSHOLDERS", "PASSES_BLOCKOUT", "MAGIC_HOURS", "SCHEDULE", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum DeepLinkParkHours implements DeepLink {
    PARKHOURS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkParkHours.PARKHOURS
        private final String link = DeepLinkParkHours.ROOT;

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    SHOWTIMES { // from class: com.disney.wdpro.commons.deeplink.DeepLinkParkHours.SHOWTIMES
        private final String link = DeepLinkConstantsKt.child(DeepLinkParkHours.ROOT, FinderConfigurationModel.SHOWTIMES_KEY);

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    ANNUAL_PASSHOLDERS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkParkHours.ANNUAL_PASSHOLDERS
        private final String link = DeepLinkConstantsKt.child(DeepLinkParkHours.ROOT, "annualpassholders");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    PASSES_BLOCKOUT { // from class: com.disney.wdpro.commons.deeplink.DeepLinkParkHours.PASSES_BLOCKOUT
        private final String link = "passesblockout";

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    MAGIC_HOURS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkParkHours.MAGIC_HOURS
        private final String link = DeepLinkConstantsKt.child(DeepLinkParkHours.ROOT, "magichours");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    SCHEDULE { // from class: com.disney.wdpro.commons.deeplink.DeepLinkParkHours.SCHEDULE
        private final String link = DeepLinkConstantsKt.child(DeepLinkParkHours.ROOT, "scheduleInformation");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    };

    public static final String PARAM_SCHEDULE = "schedule";
    private static final String ROOT = "parkhours";

    /* synthetic */ DeepLinkParkHours(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
