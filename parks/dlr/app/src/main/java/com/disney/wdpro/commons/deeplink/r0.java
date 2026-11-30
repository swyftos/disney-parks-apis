package com.disney.wdpro.commons.deeplink;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/r0;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "AUDIO_TOURS", "RECOMMENDER", "EXTENDED_CATEGORIES", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum r0 implements com.disney.wdpro.commons.deeplink.c {
    AUDIO_TOURS { // from class: com.disney.wdpro.commons.deeplink.r0.a

        @NotNull
        private final String link = g.a("map", "audiotours");

        @Override // com.disney.wdpro.commons.deeplink.r0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    RECOMMENDER { // from class: com.disney.wdpro.commons.deeplink.r0.c

        @NotNull
        private final String link = g.a("map", "recommender");

        @Override // com.disney.wdpro.commons.deeplink.r0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    EXTENDED_CATEGORIES { // from class: com.disney.wdpro.commons.deeplink.r0.b

        @NotNull
        private final String link = g.a("map", "extended-categories");

        @Override // com.disney.wdpro.commons.deeplink.r0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ r0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static EnumEntries<r0> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.commons.deeplink.c
    @NotNull
    public abstract /* synthetic */ String getLink();
}
