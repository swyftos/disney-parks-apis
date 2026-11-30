package com.disney.wdpro.commons.deeplink;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/x;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "MY_GENIE_DAY", "EXPEDITED_ACCESS_SELECTION", "EXPEDITED_ACCESS_LEGAL", "PARK_PASS_DETAIL", "NON_STANDARD_DETAIL", "FDS_SELECTION", "FDS_CANCEL", "REDEMPTION", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum x implements com.disney.wdpro.commons.deeplink.c {
    MY_GENIE_DAY { // from class: com.disney.wdpro.commons.deeplink.x.e

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("magicaccess", "mygenieday");

        @Override // com.disney.wdpro.commons.deeplink.x, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    EXPEDITED_ACCESS_SELECTION { // from class: com.disney.wdpro.commons.deeplink.x.b

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("magicaccess", "expeditedaccess/selection");

        @Override // com.disney.wdpro.commons.deeplink.x, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    EXPEDITED_ACCESS_LEGAL { // from class: com.disney.wdpro.commons.deeplink.x.a

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("magicaccess", "expeditedaccess/legal");

        @Override // com.disney.wdpro.commons.deeplink.x, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    PARK_PASS_DETAIL { // from class: com.disney.wdpro.commons.deeplink.x.g

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("magicaccess", "parkpass/detail");

        @Override // com.disney.wdpro.commons.deeplink.x, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    NON_STANDARD_DETAIL { // from class: com.disney.wdpro.commons.deeplink.x.f

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("magicaccess", "nonstandard/detail");

        @Override // com.disney.wdpro.commons.deeplink.x, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    FDS_SELECTION { // from class: com.disney.wdpro.commons.deeplink.x.d

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("magicaccess", "fds");

        @Override // com.disney.wdpro.commons.deeplink.x, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    FDS_CANCEL { // from class: com.disney.wdpro.commons.deeplink.x.c

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("magicaccess", "fds/cancel");

        @Override // com.disney.wdpro.commons.deeplink.x, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    REDEMPTION { // from class: com.disney.wdpro.commons.deeplink.x.h

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("magicaccess", "redeem");

        @Override // com.disney.wdpro.commons.deeplink.x, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ x(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static EnumEntries<x> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.commons.deeplink.c
    @NotNull
    public abstract /* synthetic */ String getLink();
}
