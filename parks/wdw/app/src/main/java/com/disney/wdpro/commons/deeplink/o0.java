package com.disney.wdpro.commons.deeplink;

import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CouchbaseResourceConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/o0;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "TICKETS_AND_PASSES", "LINK_TICKETS_AND_PASSES", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum o0 implements c {
    TICKETS_AND_PASSES { // from class: com.disney.wdpro.commons.deeplink.o0.b

        @NotNull
        private final String link = "tickets_and_passes";

        @Override // com.disney.wdpro.commons.deeplink.o0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    LINK_TICKETS_AND_PASSES { // from class: com.disney.wdpro.commons.deeplink.o0.a

        @NotNull
        private final String link = g.a(CouchbaseResourceConstants.HelpDeskConstants.TICKETS, "link");

        @Override // com.disney.wdpro.commons.deeplink.o0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ o0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static EnumEntries<o0> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.commons.deeplink.c
    @NotNull
    public abstract /* synthetic */ String getLink();
}
