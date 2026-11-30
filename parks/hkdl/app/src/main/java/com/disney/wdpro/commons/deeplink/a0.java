package com.disney.wdpro.commons.deeplink;

import com.disney.wdpro.facility.model.FinderConfigurationModel;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/a0;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "PARKHOURS", "SHOWTIMES", "ANNUAL_PASSHOLDERS", "PASSES_BLOCKOUT", "MAGIC_HOURS", "SCHEDULE", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum a0 implements com.disney.wdpro.commons.deeplink.c {
    PARKHOURS { // from class: com.disney.wdpro.commons.deeplink.a0.c
        private final String link = "parkhours";

        @Override // com.disney.wdpro.commons.deeplink.a0, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    SHOWTIMES { // from class: com.disney.wdpro.commons.deeplink.a0.f
        private final String link = g.a("parkhours", FinderConfigurationModel.SHOWTIMES_KEY);

        @Override // com.disney.wdpro.commons.deeplink.a0, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    ANNUAL_PASSHOLDERS { // from class: com.disney.wdpro.commons.deeplink.a0.a
        private final String link = g.a("parkhours", "annualpassholders");

        @Override // com.disney.wdpro.commons.deeplink.a0, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    PASSES_BLOCKOUT { // from class: com.disney.wdpro.commons.deeplink.a0.d
        private final String link = "passesblockout";

        @Override // com.disney.wdpro.commons.deeplink.a0, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    MAGIC_HOURS { // from class: com.disney.wdpro.commons.deeplink.a0.b
        private final String link = g.a("parkhours", "magichours");

        @Override // com.disney.wdpro.commons.deeplink.a0, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    },
    SCHEDULE { // from class: com.disney.wdpro.commons.deeplink.a0.e
        private final String link = g.a("parkhours", "scheduleInformation");

        @Override // com.disney.wdpro.commons.deeplink.a0, com.disney.wdpro.commons.deeplink.c
        public String getLink() {
            return this.link;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ a0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static EnumEntries<a0> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.commons.deeplink.c
    public abstract /* synthetic */ String getLink();
}
