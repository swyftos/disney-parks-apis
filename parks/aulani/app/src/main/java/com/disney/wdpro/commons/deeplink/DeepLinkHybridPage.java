package com.disney.wdpro.commons.deeplink;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0001\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkHybridPage;", "", "Lcom/disney/wdpro/commons/deeplink/DeepLink;", "(Ljava/lang/String;I)V", "HYBRID_PAGE", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum DeepLinkHybridPage implements DeepLink {
    HYBRID_PAGE { // from class: com.disney.wdpro.commons.deeplink.DeepLinkHybridPage.HYBRID_PAGE
        private final String link = DeepLinkHybridPage.ROOT;

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    };

    public static final String HYBRID_PAGE_FOUNDATION_PARAM = "foundation";
    public static final String HYBRID_PAGE_HIDE_TITLE_PARAM = "hideTitle";
    public static final String HYBRID_PAGE_REDIRECT_PARAM = "redirect";
    public static final String HYBRID_PAGE_TITLE_PARAM = "title";
    public static final String HYBRID_PAGE_URL_PARAM = "url";
    private static final String ROOT = "hybridpage";

    /* synthetic */ DeepLinkHybridPage(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
