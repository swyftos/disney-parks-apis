package com.disney.wdpro.commons.deeplink;

import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.flutter.park.badging.NotificationCenterDocumentsChangeListener;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/y;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "NOTIFICATION_CENTER", "NOTIFICATION_CENTER_DETAILS", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum y implements c {
    NOTIFICATION_CENTER { // from class: com.disney.wdpro.commons.deeplink.y.a
        private final String link = NotificationCenterDocumentsChangeListener.NOTIFICATION_CENTER_PUBLIC_CHANNEL_NAME;

        @Override // com.disney.wdpro.commons.deeplink.y, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    NOTIFICATION_CENTER_DETAILS { // from class: com.disney.wdpro.commons.deeplink.y.b
        private final String link = g.a(NotificationCenterDocumentsChangeListener.NOTIFICATION_CENTER_PUBLIC_CHANNEL_NAME, UXProxyConstants.InvisibleChallenge.DETAILS_KEY);

        @Override // com.disney.wdpro.commons.deeplink.y, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ y(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static EnumEntries<y> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.commons.deeplink.c
    public abstract /* synthetic */ String getLink();
}
