package com.disney.wdpro.commons.deeplink;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0001\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000fB\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkTicketSales;", "", "Lcom/disney/wdpro/commons/deeplink/DeepLink;", "(Ljava/lang/String;I)V", "TICKETS", "ROOT_TICKET_SALES", "ROOT_MY_TICKETS", "MY_TICKETS", "ROOT_CHOOSE_TICKETS", "CHOOSE_TICKETS", "THEME_PARK_TICKET", "BUY", "LINKING", "OVERVIEW", "VIEW", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum DeepLinkTicketSales implements DeepLink {
    TICKETS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkTicketSales.TICKETS
        private final String link = DeepLinkTicketSales.ROOT_TICKETS;

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    ROOT_TICKET_SALES { // from class: com.disney.wdpro.commons.deeplink.DeepLinkTicketSales.ROOT_TICKET_SALES
        private final String link = DeepLinkTicketSales.ROOT;

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    ROOT_MY_TICKETS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkTicketSales.ROOT_MY_TICKETS
        private final String link = "passesrenew";

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    MY_TICKETS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkTicketSales.MY_TICKETS
        private final String link = DeepLinkConstantsKt.child(DeepLinkTicketSales.ROOT, "passesrenew");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    ROOT_CHOOSE_TICKETS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkTicketSales.ROOT_CHOOSE_TICKETS
        private final String link = "choosetickets";

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    CHOOSE_TICKETS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkTicketSales.CHOOSE_TICKETS
        private final String link = DeepLinkConstantsKt.child(DeepLinkTicketSales.ROOT, "choosetickets");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    THEME_PARK_TICKET { // from class: com.disney.wdpro.commons.deeplink.DeepLinkTicketSales.THEME_PARK_TICKET
        private final String link = DeepLinkConstantsKt.child(DeepLinkTicketSales.ROOT, "themeparkticket");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    BUY { // from class: com.disney.wdpro.commons.deeplink.DeepLinkTicketSales.BUY
        private final String link = DeepLinkConstantsKt.child(DeepLinkTicketSales.ROOT_TICKETS, "buy");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    LINKING { // from class: com.disney.wdpro.commons.deeplink.DeepLinkTicketSales.LINKING
        private final String link = DeepLinkConstantsKt.child(DeepLinkTicketSales.ROOT_TICKETS, "linking");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    OVERVIEW { // from class: com.disney.wdpro.commons.deeplink.DeepLinkTicketSales.OVERVIEW
        private final String link = DeepLinkConstantsKt.child(DeepLinkTicketSales.ROOT_TICKETS, "overview");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    VIEW { // from class: com.disney.wdpro.commons.deeplink.DeepLinkTicketSales.VIEW
        private final String link = DeepLinkConstantsKt.child(DeepLinkTicketSales.ROOT_TICKETS, "view");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    };

    private static final String ROOT = "ticketsales";
    private static final String ROOT_TICKETS = "tickets";

    /* synthetic */ DeepLinkTicketSales(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
