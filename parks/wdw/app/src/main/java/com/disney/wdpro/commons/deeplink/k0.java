package com.disney.wdpro.commons.deeplink;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/k0;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "DIGITAL_KEY", "RESORT_DETAILS", "CHECK_IN", "UPDATE_CHECK_IN", "OPEN_PDF", "LEARN_MORE", "OPEN_VIDEO", "FOLIO", "SELF_ENCODE", "DIGITAL_KEY_NEW", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum k0 implements com.disney.wdpro.commons.deeplink.c {
    DIGITAL_KEY { // from class: com.disney.wdpro.commons.deeplink.k0.b

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("Resort_eServices", "digital_key");

        @Override // com.disney.wdpro.commons.deeplink.k0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    RESORT_DETAILS { // from class: com.disney.wdpro.commons.deeplink.k0.h

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("Resort_eServices", "my_resort");

        @Override // com.disney.wdpro.commons.deeplink.k0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    CHECK_IN { // from class: com.disney.wdpro.commons.deeplink.k0.a

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("Resort_eServices", "olci");

        @Override // com.disney.wdpro.commons.deeplink.k0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    UPDATE_CHECK_IN { // from class: com.disney.wdpro.commons.deeplink.k0.j

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("Resort_eServices", "update_olci");

        @Override // com.disney.wdpro.commons.deeplink.k0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    OPEN_PDF { // from class: com.disney.wdpro.commons.deeplink.k0.f

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("Resort_eServices", "open_pdf");

        @Override // com.disney.wdpro.commons.deeplink.k0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    LEARN_MORE { // from class: com.disney.wdpro.commons.deeplink.k0.e

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("Resort_eServices", "learn_more");

        @Override // com.disney.wdpro.commons.deeplink.k0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    OPEN_VIDEO { // from class: com.disney.wdpro.commons.deeplink.k0.g

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("Resort_eServices", "open_video");

        @Override // com.disney.wdpro.commons.deeplink.k0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    FOLIO { // from class: com.disney.wdpro.commons.deeplink.k0.d

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("Resort_eServices", "folio");

        @Override // com.disney.wdpro.commons.deeplink.k0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    SELF_ENCODE { // from class: com.disney.wdpro.commons.deeplink.k0.i

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("Resort_eServices", "selfencode/encoder");

        @Override // com.disney.wdpro.commons.deeplink.k0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    DIGITAL_KEY_NEW { // from class: com.disney.wdpro.commons.deeplink.k0.c

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("Resort_eServices", "digital_key/new");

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
