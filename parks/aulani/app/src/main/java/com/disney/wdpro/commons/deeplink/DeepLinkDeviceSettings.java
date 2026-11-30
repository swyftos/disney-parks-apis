package com.disney.wdpro.commons.deeplink;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkDeviceSettings;", "", "Lcom/disney/wdpro/commons/deeplink/DeepLink;", "(Ljava/lang/String;I)V", "DEVICE_SETTINGS", "APP_SETTINGS", "LOCATION_SETTINGS", "NOTIFICATION_SETTINGS", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum DeepLinkDeviceSettings implements DeepLink {
    DEVICE_SETTINGS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkDeviceSettings.DEVICE_SETTINGS
        private final String link = DeepLinkConstantsKt.child(DeepLinkDeviceSettings.ROOT, "devicesettings");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    APP_SETTINGS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkDeviceSettings.APP_SETTINGS
        private final String link = DeepLinkConstantsKt.child(DeepLinkDeviceSettings.ROOT, "appsettings");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    LOCATION_SETTINGS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkDeviceSettings.LOCATION_SETTINGS
        private final String link = DeepLinkConstantsKt.child(DeepLinkDeviceSettings.ROOT, "locationsettings");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    NOTIFICATION_SETTINGS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkDeviceSettings.NOTIFICATION_SETTINGS
        private final String link = DeepLinkConstantsKt.child(DeepLinkDeviceSettings.ROOT, "notificationsettings");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    };

    private static final String ROOT = "system";

    /* synthetic */ DeepLinkDeviceSettings(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
