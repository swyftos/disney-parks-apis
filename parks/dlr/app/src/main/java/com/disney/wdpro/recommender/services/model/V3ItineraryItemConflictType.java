package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3ItineraryItemConflictType;", "", ServicesConstants.VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PROMPT_GUEST", "SOFT_OVERLAP", "HARD_OVERLAP", "NOT_OPERATING", "WAIT_TIME_LONGER", "PLANNING_PARTY_CHANGE", "INVALID_ACCOUTREMENT", "HARD_NOT_OPERATING", "GAP_FILL", "NO_LONGER_RECOMMENDED", "ALREADY_PLANNED", "REMOVED_PRIORITY_EXPERIENCE", "NEW_PRIORITY_EXPERIENCE", "NO_GENIE_PLUS", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public enum V3ItineraryItemConflictType {
    PROMPT_GUEST("PROMPT_GUEST"),
    SOFT_OVERLAP("SOFT_OVERLAP"),
    HARD_OVERLAP("HARD_OVERLAP"),
    NOT_OPERATING("NOT_OPERATING"),
    WAIT_TIME_LONGER("WAIT_TIME_LONGER"),
    PLANNING_PARTY_CHANGE("PLANNING_PARTY_CHANGE"),
    INVALID_ACCOUTREMENT("INVALID_ACCOUTREMENT"),
    HARD_NOT_OPERATING("HARD_NOT_OPERATING"),
    GAP_FILL("GAP_FILL"),
    NO_LONGER_RECOMMENDED("NO_LONGER_RECOMMENDED"),
    ALREADY_PLANNED("ALREADY_PLANNED"),
    REMOVED_PRIORITY_EXPERIENCE("REMOVED_PRIORITY_EXPERIENCE"),
    NEW_PRIORITY_EXPERIENCE("NEW_PRIORITY_EXPERIENCE"),
    NO_GENIE_PLUS("NO_GENIE_PLUS");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String value;

    V3ItineraryItemConflictType(String str) {
        this.value = str;
    }

    @NotNull
    public static EnumEntries<V3ItineraryItemConflictType> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
