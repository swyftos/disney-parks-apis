package com.disney.wdpro.commons.deeplink;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/k0;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "SPECIAL_EVENTS", "BUY", "LINKING", "OVERVIEW", "VIEW", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum k0 implements com.disney.wdpro.commons.deeplink.c {
    SPECIAL_EVENTS { // from class: com.disney.wdpro.commons.deeplink.k0.d

        @NotNull
        private final String link = "specialevents";

        @Override // com.disney.wdpro.commons.deeplink.k0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    BUY { // from class: com.disney.wdpro.commons.deeplink.k0.a

        @NotNull
        private final String link = g.a("specialevents", "buy");

        @Override // com.disney.wdpro.commons.deeplink.k0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    LINKING { // from class: com.disney.wdpro.commons.deeplink.k0.b

        @NotNull
        private final String link = g.a("specialevents", "linking");

        @Override // com.disney.wdpro.commons.deeplink.k0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    OVERVIEW { // from class: com.disney.wdpro.commons.deeplink.k0.c

        @NotNull
        private final String link = g.a("specialevents", "overview");

        @Override // com.disney.wdpro.commons.deeplink.k0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    VIEW { // from class: com.disney.wdpro.commons.deeplink.k0.e

        @NotNull
        private final String link = g.a("specialevents", "view");

        @Override // com.disney.wdpro.commons.deeplink.k0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ k0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static EnumEntries<k0> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.commons.deeplink.c
    @NotNull
    public abstract /* synthetic */ String getLink();
}
