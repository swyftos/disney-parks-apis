package com.disney.wdpro.commons.deeplink;

import com.disney.wdpro.dine.util.DineCrashHelper;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/q;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "FINDER", "HOME", "SEARCH", "MY_PLANS", "ADD_PLAN", "DIRECTIONS", "HELP", "PRIVACY", DineCrashHelper.DINE_RESERVATION_DETAIL, "NBE", "LINK_TO_ACCOUNT", "MOBILE_DEVICE_NOTIFICATIONS", "VIEW_MENU", "DASHBOARD", "FINDER_PATH", "HOME_PATH", "MORE_SCREEN", "CHECK_LIST", "FIND_ON_MAP", "CALL_TO_BOOK", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum q implements com.disney.wdpro.commons.deeplink.c {
    FINDER { // from class: com.disney.wdpro.commons.deeplink.q.g

        @NotNull
        private final String link = "finder";

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    HOME { // from class: com.disney.wdpro.commons.deeplink.q.k

        @NotNull
        private final String link = "home";

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    SEARCH { // from class: com.disney.wdpro.commons.deeplink.q.s

        @NotNull
        private final String link = "search";

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    MY_PLANS { // from class: com.disney.wdpro.commons.deeplink.q.p

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "myplans");

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    ADD_PLAN { // from class: com.disney.wdpro.commons.deeplink.q.a

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "addplan");

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    DIRECTIONS { // from class: com.disney.wdpro.commons.deeplink.q.f

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "directions");

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    HELP { // from class: com.disney.wdpro.commons.deeplink.q.j

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "help");

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    PRIVACY { // from class: com.disney.wdpro.commons.deeplink.q.r

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "privacy");

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    DETAIL { // from class: com.disney.wdpro.commons.deeplink.q.e

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "detail");

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    NBE { // from class: com.disney.wdpro.commons.deeplink.q.q

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "nbe");

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    LINK_TO_ACCOUNT { // from class: com.disney.wdpro.commons.deeplink.q.m

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", com.disney.wdpro.dash.dao.t.LINK_TO_ACCOUNT_ID);

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    MOBILE_DEVICE_NOTIFICATIONS { // from class: com.disney.wdpro.commons.deeplink.q.n

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "mobiledevicenotifications");

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    VIEW_MENU { // from class: com.disney.wdpro.commons.deeplink.q.t

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "viewmenu");

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    DASHBOARD { // from class: com.disney.wdpro.commons.deeplink.q.d

        @NotNull
        private final String link = "homescreen";

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    FINDER_PATH { // from class: com.disney.wdpro.commons.deeplink.q.h

        @NotNull
        private final String link = "finder";

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    HOME_PATH { // from class: com.disney.wdpro.commons.deeplink.q.l

        @NotNull
        private final String link = "home";

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    MORE_SCREEN { // from class: com.disney.wdpro.commons.deeplink.q.o

        @NotNull
        private final String link = "menu";

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    CHECK_LIST { // from class: com.disney.wdpro.commons.deeplink.q.c

        @NotNull
        private final String link = "checklist";

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    FIND_ON_MAP { // from class: com.disney.wdpro.commons.deeplink.q.i

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "findonmap");

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    CALL_TO_BOOK { // from class: com.disney.wdpro.commons.deeplink.q.b

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "calltobook");

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ q(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static EnumEntries<q> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.commons.deeplink.c
    @NotNull
    public abstract /* synthetic */ String getLink();
}
