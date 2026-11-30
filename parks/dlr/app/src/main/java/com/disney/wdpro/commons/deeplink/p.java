package com.disney.wdpro.commons.deeplink;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/p;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "FASTPASS", "STDFP", "NSTDFP", "AVAILABILITY_LIST", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum p implements com.disney.wdpro.commons.deeplink.c {
    FASTPASS { // from class: com.disney.wdpro.commons.deeplink.p.b

        @NotNull
        private final String link = "fastpass";

        @Override // com.disney.wdpro.commons.deeplink.p, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    STDFP { // from class: com.disney.wdpro.commons.deeplink.p.d

        @NotNull
        private final String link = g.a("fastpass", "stdfp");

        @Override // com.disney.wdpro.commons.deeplink.p, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    NSTDFP { // from class: com.disney.wdpro.commons.deeplink.p.c

        @NotNull
        private final String link = g.a("fastpass", "nstdfp");

        @Override // com.disney.wdpro.commons.deeplink.p, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    AVAILABILITY_LIST { // from class: com.disney.wdpro.commons.deeplink.p.a

        @NotNull
        private final String link = g.a("fastpass", "facilities_list");

        @Override // com.disney.wdpro.commons.deeplink.p, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ p(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static EnumEntries<p> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.commons.deeplink.c
    @NotNull
    public abstract /* synthetic */ String getLink();
}
