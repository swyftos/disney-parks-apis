package com.disney.wdpro.commons.deeplink;

import com.disney.wdpro.commerce_hybrid_ui.park_reservations.utils.HybridUtilities;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/b0;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "BACK", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum b0 implements c {
    BACK { // from class: com.disney.wdpro.commons.deeplink.b0.a

        @NotNull
        private final String link = g.a("navigation", HybridUtilities.KEY_NAME_DISMISS_BUTTON);

        @Override // com.disney.wdpro.commons.deeplink.b0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ b0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static EnumEntries<b0> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.commons.deeplink.c
    @NotNull
    public abstract /* synthetic */ String getLink();
}
