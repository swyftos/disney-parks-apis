package com.disney.wdpro.ma.das.ui.navigation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenType;", "", "<init>", "(Ljava/lang/String;I)V", "SELECT_PRIMARY", "CREATE_PARTY", "JAM", "REVIEW_AND_CONFIRM", "IMPORTANT_DETAILS", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public enum DasNavigationScreenType {
    SELECT_PRIMARY,
    CREATE_PARTY,
    JAM,
    REVIEW_AND_CONFIRM,
    IMPORTANT_DETAILS;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<DasNavigationScreenType> getEntries() {
        return $ENTRIES;
    }
}
