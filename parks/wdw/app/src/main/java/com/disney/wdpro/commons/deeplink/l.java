package com.disney.wdpro.commons.deeplink;

import com.disney.wdpro.commerce_hybrid_ui.dine.config.DineHybridConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/l;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "DINING", "RESERVE", "LINK", "ITINERARY", "MAP_VIEW", "RESTAURANT_LIST", "RESTAURANT_MENU", "MOBILE_FOOD_ORDERS", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum l implements com.disney.wdpro.commons.deeplink.c {
    DINING { // from class: com.disney.wdpro.commons.deeplink.l.a

        @NotNull
        private final String link = DineHybridConstants.DEEP_LINK;

        @Override // com.disney.wdpro.commons.deeplink.l, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    RESERVE { // from class: com.disney.wdpro.commons.deeplink.l.f

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a(DineHybridConstants.DEEP_LINK, "reserve");

        @Override // com.disney.wdpro.commons.deeplink.l, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    LINK { // from class: com.disney.wdpro.commons.deeplink.l.c

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a(DineHybridConstants.DEEP_LINK, "link");

        @Override // com.disney.wdpro.commons.deeplink.l, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    ITINERARY { // from class: com.disney.wdpro.commons.deeplink.l.b

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a(DineHybridConstants.DEEP_LINK, "itinerary");

        @Override // com.disney.wdpro.commons.deeplink.l, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    MAP_VIEW { // from class: com.disney.wdpro.commons.deeplink.l.d

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a(DineHybridConstants.DEEP_LINK, "Map_View");

        @Override // com.disney.wdpro.commons.deeplink.l, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    RESTAURANT_LIST { // from class: com.disney.wdpro.commons.deeplink.l.g

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a(DineHybridConstants.DEEP_LINK, "Restaurant_List");

        @Override // com.disney.wdpro.commons.deeplink.l, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    RESTAURANT_MENU { // from class: com.disney.wdpro.commons.deeplink.l.h

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a(DineHybridConstants.DEEP_LINK, "menu");

        @Override // com.disney.wdpro.commons.deeplink.l, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    MOBILE_FOOD_ORDERS { // from class: com.disney.wdpro.commons.deeplink.l.e

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a(DineHybridConstants.DEEP_LINK, "mobileorders");

        @Override // com.disney.wdpro.commons.deeplink.l, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ l(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static EnumEntries<l> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.commons.deeplink.c
    @NotNull
    public abstract /* synthetic */ String getLink();
}
