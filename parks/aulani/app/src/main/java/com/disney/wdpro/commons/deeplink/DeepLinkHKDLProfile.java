package com.disney.wdpro.commons.deeplink;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.bridge.BridgeResult;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkHKDLProfile;", "", "Lcom/disney/wdpro/commons/deeplink/DeepLink;", "(Ljava/lang/String;I)V", "HKDL_LOGIN", "HKDL_CREATE_ACCOUNT", "HKDL_PROFILE", "HKDL_GENERIC_WEB_VIEW", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum DeepLinkHKDLProfile implements DeepLink {
    HKDL_LOGIN { // from class: com.disney.wdpro.commons.deeplink.DeepLinkHKDLProfile.HKDL_LOGIN
        private final String link = DeepLinkConstantsKt.child(DeepLinkHKDLProfile.ROOT, BridgeResult.LOGIN);

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    HKDL_CREATE_ACCOUNT { // from class: com.disney.wdpro.commons.deeplink.DeepLinkHKDLProfile.HKDL_CREATE_ACCOUNT
        private final String link = DeepLinkConstantsKt.child(DeepLinkHKDLProfile.ROOT, "createaccount");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    HKDL_PROFILE { // from class: com.disney.wdpro.commons.deeplink.DeepLinkHKDLProfile.HKDL_PROFILE
        private final String link = DeepLinkConstantsKt.child(DeepLinkHKDLProfile.ROOT, "profile");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    HKDL_GENERIC_WEB_VIEW { // from class: com.disney.wdpro.commons.deeplink.DeepLinkHKDLProfile.HKDL_GENERIC_WEB_VIEW
        private final String link = DeepLinkConstantsKt.child(DeepLinkHKDLProfile.ROOT, "genericwebview");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    };

    private static final String ROOT = "hkdlprofile";

    /* synthetic */ DeepLinkHKDLProfile(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
