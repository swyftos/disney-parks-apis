package com.disney.wdpro.commons.deeplink;

import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.flutter.park.fragments.HomeScreenFlutterFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/o;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "FINDER", "HOME", "SEARCH", "MY_PLANS", "ADD_PLAN", "DIRECTIONS", "HELP", "PRIVACY", "DETAIL", "NBE", "LINK_TO_ACCOUNT", "MOBILE_DEVICE_NOTIFICATIONS", "VIEW_MENU", "DASHBOARD", "FINDER_PATH", "HOME_PATH", "MORE_SCREEN", "CHECK_LIST", "FIND_ON_MAP", "CALL_TO_BOOK", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum o implements com.disney.wdpro.commons.deeplink.c {
    FINDER { // from class: com.disney.wdpro.commons.deeplink.o.g
        private final String link = "finder";

        @Override // com.disney.wdpro.commons.deeplink.o, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    HOME { // from class: com.disney.wdpro.commons.deeplink.o.k
        private final String link = "home";

        @Override // com.disney.wdpro.commons.deeplink.o, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    SEARCH { // from class: com.disney.wdpro.commons.deeplink.o.s
        private final String link = "search";

        @Override // com.disney.wdpro.commons.deeplink.o, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    MY_PLANS { // from class: com.disney.wdpro.commons.deeplink.o.p
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "myplans");

        @Override // com.disney.wdpro.commons.deeplink.o, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    ADD_PLAN { // from class: com.disney.wdpro.commons.deeplink.o.a
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "addplan");

        @Override // com.disney.wdpro.commons.deeplink.o, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    DIRECTIONS { // from class: com.disney.wdpro.commons.deeplink.o.f
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "directions");

        @Override // com.disney.wdpro.commons.deeplink.o, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    HELP { // from class: com.disney.wdpro.commons.deeplink.o.j
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "help");

        @Override // com.disney.wdpro.commons.deeplink.o, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    PRIVACY { // from class: com.disney.wdpro.commons.deeplink.o.r
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "privacy");

        @Override // com.disney.wdpro.commons.deeplink.o, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    DETAIL { // from class: com.disney.wdpro.commons.deeplink.o.e
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", UXProxyConstants.Telemetry.DETAIL_KEY);

        @Override // com.disney.wdpro.commons.deeplink.o, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    NBE { // from class: com.disney.wdpro.commons.deeplink.o.q
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "nbe");

        @Override // com.disney.wdpro.commons.deeplink.o, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    LINK_TO_ACCOUNT { // from class: com.disney.wdpro.commons.deeplink.o.m
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "linktoaccount");

        @Override // com.disney.wdpro.commons.deeplink.o, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    MOBILE_DEVICE_NOTIFICATIONS { // from class: com.disney.wdpro.commons.deeplink.o.n
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "mobiledevicenotifications");

        @Override // com.disney.wdpro.commons.deeplink.o, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    VIEW_MENU { // from class: com.disney.wdpro.commons.deeplink.o.t
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "viewmenu");

        @Override // com.disney.wdpro.commons.deeplink.o, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    DASHBOARD { // from class: com.disney.wdpro.commons.deeplink.o.d
        private final String link = HomeScreenFlutterFragment.HOME_SCREEN_ROUTE;

        @Override // com.disney.wdpro.commons.deeplink.o, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    FINDER_PATH { // from class: com.disney.wdpro.commons.deeplink.o.h
        private final String link = "finder";

        @Override // com.disney.wdpro.commons.deeplink.o, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    HOME_PATH { // from class: com.disney.wdpro.commons.deeplink.o.l
        private final String link = "home";

        @Override // com.disney.wdpro.commons.deeplink.o, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    MORE_SCREEN { // from class: com.disney.wdpro.commons.deeplink.o.o
        private final String link = "menu";

        @Override // com.disney.wdpro.commons.deeplink.o, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    CHECK_LIST { // from class: com.disney.wdpro.commons.deeplink.o.c
        private final String link = "checklist";

        @Override // com.disney.wdpro.commons.deeplink.o, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    FIND_ON_MAP { // from class: com.disney.wdpro.commons.deeplink.o.i
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "findonmap");

        @Override // com.disney.wdpro.commons.deeplink.o, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    CALL_TO_BOOK { // from class: com.disney.wdpro.commons.deeplink.o.b
        private final String link = com.disney.wdpro.commons.deeplink.g.a("finder", "calltobook");

        @Override // com.disney.wdpro.commons.deeplink.o, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ o(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static EnumEntries<o> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.commons.deeplink.c
    public abstract /* synthetic */ String getLink();
}
