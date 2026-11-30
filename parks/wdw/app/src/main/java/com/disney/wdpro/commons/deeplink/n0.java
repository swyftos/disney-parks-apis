package com.disney.wdpro.commons.deeplink;

import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CouchbaseResourceConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/n0;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "TICKETS", "ROOT_TICKET_SALES", "ROOT_MY_TICKETS", "MY_TICKETS", "ROOT_CHOOSE_TICKETS", "CHOOSE_TICKETS", "THEME_PARK_TICKET", "BUY", "LINKING", "OVERVIEW", "VIEW", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum n0 implements com.disney.wdpro.commons.deeplink.c {
    TICKETS { // from class: com.disney.wdpro.commons.deeplink.n0.j

        @NotNull
        private final String link = CouchbaseResourceConstants.HelpDeskConstants.TICKETS;

        @Override // com.disney.wdpro.commons.deeplink.n0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    ROOT_TICKET_SALES { // from class: com.disney.wdpro.commons.deeplink.n0.h

        @NotNull
        private final String link = "ticketsales";

        @Override // com.disney.wdpro.commons.deeplink.n0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    ROOT_MY_TICKETS { // from class: com.disney.wdpro.commons.deeplink.n0.g

        @NotNull
        private final String link = "passesrenew";

        @Override // com.disney.wdpro.commons.deeplink.n0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    MY_TICKETS { // from class: com.disney.wdpro.commons.deeplink.n0.d

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("ticketsales", "passesrenew");

        @Override // com.disney.wdpro.commons.deeplink.n0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    ROOT_CHOOSE_TICKETS { // from class: com.disney.wdpro.commons.deeplink.n0.f

        @NotNull
        private final String link = "choosetickets";

        @Override // com.disney.wdpro.commons.deeplink.n0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    CHOOSE_TICKETS { // from class: com.disney.wdpro.commons.deeplink.n0.b

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("ticketsales", "choosetickets");

        @Override // com.disney.wdpro.commons.deeplink.n0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    THEME_PARK_TICKET { // from class: com.disney.wdpro.commons.deeplink.n0.i

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("ticketsales", "themeparkticket");

        @Override // com.disney.wdpro.commons.deeplink.n0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    BUY { // from class: com.disney.wdpro.commons.deeplink.n0.a

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a(CouchbaseResourceConstants.HelpDeskConstants.TICKETS, "buy");

        @Override // com.disney.wdpro.commons.deeplink.n0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    LINKING { // from class: com.disney.wdpro.commons.deeplink.n0.c

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a(CouchbaseResourceConstants.HelpDeskConstants.TICKETS, "linking");

        @Override // com.disney.wdpro.commons.deeplink.n0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    OVERVIEW { // from class: com.disney.wdpro.commons.deeplink.n0.e

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a(CouchbaseResourceConstants.HelpDeskConstants.TICKETS, "overview");

        @Override // com.disney.wdpro.commons.deeplink.n0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    VIEW { // from class: com.disney.wdpro.commons.deeplink.n0.k

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a(CouchbaseResourceConstants.HelpDeskConstants.TICKETS, "view");

        @Override // com.disney.wdpro.commons.deeplink.n0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ n0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static EnumEntries<n0> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.commons.deeplink.c
    @NotNull
    public abstract /* synthetic */ String getLink();
}
