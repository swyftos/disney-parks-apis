package com.disney.wdpro.commons.deeplink;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/d;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "PASSES", "BUY", "LINKING", "OVERVIEW", "VIEW", "AP_BLOCKOUT_HYBRID", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum d implements com.disney.wdpro.commons.deeplink.c {
    PASSES { // from class: com.disney.wdpro.commons.deeplink.d.e
        private final String link = "passes";

        @Override // com.disney.wdpro.commons.deeplink.d, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    BUY { // from class: com.disney.wdpro.commons.deeplink.d.b
        private final String link = g.a("passes", "buy");

        @Override // com.disney.wdpro.commons.deeplink.d, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    LINKING { // from class: com.disney.wdpro.commons.deeplink.d.c
        private final String link = g.a("passes", "linking");

        @Override // com.disney.wdpro.commons.deeplink.d, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    OVERVIEW { // from class: com.disney.wdpro.commons.deeplink.d.d
        private final String link = g.a("passes", "overview");

        @Override // com.disney.wdpro.commons.deeplink.d, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    VIEW { // from class: com.disney.wdpro.commons.deeplink.d.f
        private final String link = g.a("passes", "view");

        @Override // com.disney.wdpro.commons.deeplink.d, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    AP_BLOCKOUT_HYBRID { // from class: com.disney.wdpro.commons.deeplink.d.a
        private final String link = g.a("annualpasses", "apblockouthybrid");

        @Override // com.disney.wdpro.commons.deeplink.d, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static EnumEntries<d> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.commons.deeplink.c
    public abstract /* synthetic */ String getLink();
}
