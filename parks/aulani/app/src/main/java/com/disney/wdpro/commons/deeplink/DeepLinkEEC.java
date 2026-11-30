package com.disney.wdpro.commons.deeplink;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0001\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u0006B\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkEEC;", "", "Lcom/disney/wdpro/commons/deeplink/DeepLink;", "(Ljava/lang/String;I)V", "LIST", "CONFIG", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum DeepLinkEEC implements DeepLink {
    LIST { // from class: com.disney.wdpro.commons.deeplink.DeepLinkEEC.LIST
        private final String link = DeepLinkConstantsKt.child(DeepLinkEEC.ROOT, DeepLinkFinder.FINDER_LIST_RESULT_STYLE);

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    CONFIG { // from class: com.disney.wdpro.commons.deeplink.DeepLinkEEC.CONFIG
        private final String link = DeepLinkConstantsKt.child(DeepLinkEEC.ROOT, ConfigurationDownloader.CONFIG_CACHE_NAME);

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    };

    public static final String AGE_GROUPS = "ageGroups";
    public static final String DEEPLINK = "deeplink";
    public static final String END_DATE = "endDate";
    public static final String FRIENDLY_ID = "id";
    public static final String QUANTITIES = "quantities";
    private static final String ROOT = "enchanting-extras";
    public static final String START_DATE = "startDate";
    public static final String TIME = "time";

    /* synthetic */ DeepLinkEEC(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
