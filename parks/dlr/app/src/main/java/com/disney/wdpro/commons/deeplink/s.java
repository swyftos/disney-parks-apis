package com.disney.wdpro.commons.deeplink;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/s;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "CONTACT_US", "CONTACT_US_EMAIL", "CONTACT_US_ZENDESK", "CALL_DIALOG", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum s implements com.disney.wdpro.commons.deeplink.c {
    CONTACT_US { // from class: com.disney.wdpro.commons.deeplink.s.b

        @NotNull
        private final String link = "contactus";

        @Override // com.disney.wdpro.commons.deeplink.s, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    CONTACT_US_EMAIL { // from class: com.disney.wdpro.commons.deeplink.s.c

        @NotNull
        private final String link = g.a("contactus", "email");

        @Override // com.disney.wdpro.commons.deeplink.s, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    CONTACT_US_ZENDESK { // from class: com.disney.wdpro.commons.deeplink.s.d

        @NotNull
        private final String link = g.a("contactus", "zendesk");

        @Override // com.disney.wdpro.commons.deeplink.s, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    CALL_DIALOG { // from class: com.disney.wdpro.commons.deeplink.s.a

        @NotNull
        private final String link = "call_dialog";

        @Override // com.disney.wdpro.commons.deeplink.s, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ s(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static EnumEntries<s> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.commons.deeplink.c
    @NotNull
    public abstract /* synthetic */ String getLink();
}
