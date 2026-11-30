package com.disney.wdpro.ma.orion.compose.ui.genieintro;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/GenieIntroLinkType;", "", "<init>", "(Ljava/lang/String;I)V", "SEE_ELIGIBLE_EXPERIENCES", "TERMS_AND_CONDITIONS", "DEEP_LINK", "NONE", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum GenieIntroLinkType {
    SEE_ELIGIBLE_EXPERIENCES,
    TERMS_AND_CONDITIONS,
    DEEP_LINK,
    NONE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<GenieIntroLinkType> getEntries() {
        return $ENTRIES;
    }
}
