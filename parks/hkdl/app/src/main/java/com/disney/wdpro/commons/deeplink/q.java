package com.disney.wdpro.commons.deeplink;

import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/q;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "CONTACT_US", "CONTACT_US_EMAIL", "CONTACT_US_ZENDESK", "CALL_DIALOG", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum q implements com.disney.wdpro.commons.deeplink.c {
    CONTACT_US { // from class: com.disney.wdpro.commons.deeplink.q.b
        private final String link = "contactus";

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    CONTACT_US_EMAIL { // from class: com.disney.wdpro.commons.deeplink.q.c
        private final String link = g.a("contactus", SensitiveDataObfuscator.SharedKeys.EMAIL);

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    CONTACT_US_ZENDESK { // from class: com.disney.wdpro.commons.deeplink.q.d
        private final String link = g.a("contactus", "zendesk");

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    CALL_DIALOG { // from class: com.disney.wdpro.commons.deeplink.q.a
        private final String link = "call_dialog";

        @Override // com.disney.wdpro.commons.deeplink.q, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ q(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static EnumEntries<q> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.commons.deeplink.c
    public abstract /* synthetic */ String getLink();
}
