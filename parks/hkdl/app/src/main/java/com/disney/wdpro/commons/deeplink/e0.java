package com.disney.wdpro.commons.deeplink;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/e0;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "CLAIM", "SUMMARY_LIST", "RESERVATION_DETAILS", "OLCI", "OLCO", "CHARGE_BARCODE", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum e0 implements com.disney.wdpro.commons.deeplink.c {
    CLAIM { // from class: com.disney.wdpro.commons.deeplink.e0.b
        private final String link = g.a("resort", "claim");

        @Override // com.disney.wdpro.commons.deeplink.e0, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    SUMMARY_LIST { // from class: com.disney.wdpro.commons.deeplink.e0.f
        private final String link = g.a("resort", "summaryList");

        @Override // com.disney.wdpro.commons.deeplink.e0, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    RESERVATION_DETAILS { // from class: com.disney.wdpro.commons.deeplink.e0.e
        private final String link = g.a("resort", "reservationDetails");

        @Override // com.disney.wdpro.commons.deeplink.e0, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    OLCI { // from class: com.disney.wdpro.commons.deeplink.e0.c
        private final String link = g.a("resort", "olci");

        @Override // com.disney.wdpro.commons.deeplink.e0, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    OLCO { // from class: com.disney.wdpro.commons.deeplink.e0.d
        private final String link = g.a("resort", "olco");

        @Override // com.disney.wdpro.commons.deeplink.e0, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    CHARGE_BARCODE { // from class: com.disney.wdpro.commons.deeplink.e0.a
        private final String link = g.a("resort", "chargeBarcode");

        @Override // com.disney.wdpro.commons.deeplink.e0, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ e0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static EnumEntries<e0> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.commons.deeplink.c
    public abstract /* synthetic */ String getLink();
}
