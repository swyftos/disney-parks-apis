package com.disney.wdpro.commons.deeplink;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/d0;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "OPP", "OPP_MOBILE_FOOD_ORDERS", "OPP_ORDER_DETAIL", "OPP_MAP_VIEW", "OPP_RESTAURANT_LIST", "OPP_FINDER_RESTAURANT_DETAIL", "OPP_RESTAURANT_ATW", "OPP_MOBILE_RESTAURANT_DETAIL", "OPP_FREEZE_ATW", "OPP_MENU", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum d0 implements com.disney.wdpro.commons.deeplink.c {
    OPP { // from class: com.disney.wdpro.commons.deeplink.d0.a

        @NotNull
        private final String link = "OPP";

        @Override // com.disney.wdpro.commons.deeplink.d0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    OPP_MOBILE_FOOD_ORDERS { // from class: com.disney.wdpro.commons.deeplink.d0.f

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("OPP", "Orders_Page");

        @Override // com.disney.wdpro.commons.deeplink.d0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    OPP_ORDER_DETAIL { // from class: com.disney.wdpro.commons.deeplink.d0.h

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("OPP", "Order_Detail_Page");

        @Override // com.disney.wdpro.commons.deeplink.d0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    OPP_MAP_VIEW { // from class: com.disney.wdpro.commons.deeplink.d0.d

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("OPP", "Map_View");

        @Override // com.disney.wdpro.commons.deeplink.d0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    OPP_RESTAURANT_LIST { // from class: com.disney.wdpro.commons.deeplink.d0.j

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("OPP", "Restaurant_List");

        @Override // com.disney.wdpro.commons.deeplink.d0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    OPP_FINDER_RESTAURANT_DETAIL { // from class: com.disney.wdpro.commons.deeplink.d0.b

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("OPP", "Detail_Page");

        @Override // com.disney.wdpro.commons.deeplink.d0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    OPP_RESTAURANT_ATW { // from class: com.disney.wdpro.commons.deeplink.d0.i

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("OPP", "Choose_Arrival_Window");

        @Override // com.disney.wdpro.commons.deeplink.d0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    OPP_MOBILE_RESTAURANT_DETAIL { // from class: com.disney.wdpro.commons.deeplink.d0.g

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("OPP", "Mobile_Order_RestaurantDetails");

        @Override // com.disney.wdpro.commons.deeplink.d0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    OPP_FREEZE_ATW { // from class: com.disney.wdpro.commons.deeplink.d0.c

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("OPP", "Freeze_Arrival_Window");

        @Override // com.disney.wdpro.commons.deeplink.d0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    OPP_MENU { // from class: com.disney.wdpro.commons.deeplink.d0.e

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("OPP", "Menu");

        @Override // com.disney.wdpro.commons.deeplink.d0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ d0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static EnumEntries<d0> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.commons.deeplink.c
    @NotNull
    public abstract /* synthetic */ String getLink();
}
