package com.disney.wdpro.commons.deeplink;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0001\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u0007B\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeeplinkMap;", "", "Lcom/disney/wdpro/commons/deeplink/DeepLink;", "(Ljava/lang/String;I)V", "AUDIO_TOURS", "RECOMMENDER", "EXTENDED_CATEGORIES", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum DeeplinkMap implements DeepLink {
    AUDIO_TOURS { // from class: com.disney.wdpro.commons.deeplink.DeeplinkMap.AUDIO_TOURS
        private final String link = DeepLinkConstantsKt.child(DeeplinkMap.ROOT, "audiotours");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    RECOMMENDER { // from class: com.disney.wdpro.commons.deeplink.DeeplinkMap.RECOMMENDER
        private final String link = DeepLinkConstantsKt.child(DeeplinkMap.ROOT, "recommender");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    EXTENDED_CATEGORIES { // from class: com.disney.wdpro.commons.deeplink.DeeplinkMap.EXTENDED_CATEGORIES
        private final String link = DeepLinkConstantsKt.child(DeeplinkMap.ROOT, "extended-categories");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    };

    public static final String ID = "id";
    private static final String ROOT = "map";

    /* synthetic */ DeeplinkMap(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
