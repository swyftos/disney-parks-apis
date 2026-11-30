package com.disney.wdpro.commons.deeplink;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0001\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkFtue;", "", "Lcom/disney/wdpro/commons/deeplink/DeepLink;", "(Ljava/lang/String;I)V", "FLOW", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum DeepLinkFtue implements DeepLink {
    FLOW { // from class: com.disney.wdpro.commons.deeplink.DeepLinkFtue.FLOW
        private final String link = "permissions";

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    };

    /* synthetic */ DeepLinkFtue(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
