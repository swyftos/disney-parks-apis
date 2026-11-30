package com.disney.wdpro.recommender.services.model.virtualqueue;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \r2\u00020\u0001:\u0002\r\u000eB!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/virtualqueue/PositionsConflict;", "Ljava/io/Serializable;", "conflictType", "Lcom/disney/wdpro/recommender/services/model/virtualqueue/PositionsConflict$PositionsConflictType;", RecommenderServiceConstants.GUEST_IDS, "", "", "<init>", "(Lcom/disney/wdpro/recommender/services/model/virtualqueue/PositionsConflict$PositionsConflictType;Ljava/util/List;)V", "getConflictType", "()Lcom/disney/wdpro/recommender/services/model/virtualqueue/PositionsConflict$PositionsConflictType;", "getGuestIds", "()Ljava/util/List;", "Companion", "PositionsConflictType", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class PositionsConflict implements Serializable {

    @NotNull
    public static final String UNKNOWN_CONFLICT_TYPE = "UNKNOWN";

    @NotNull
    private final PositionsConflictType conflictType;

    @NotNull
    private final List<String> guestIds;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/virtualqueue/PositionsConflict$PositionsConflictType;", "", ServicesConstants.VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", PositionsConflict.UNKNOWN_CONFLICT_TYPE, "ALREADY_IN_QUEUE", "IN_ANOTHER_QUEUE", "INVALID_GUEST", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum PositionsConflictType {
        UNKNOWN(PositionsConflict.UNKNOWN_CONFLICT_TYPE),
        ALREADY_IN_QUEUE("ALREADY_IN_QUEUE"),
        IN_ANOTHER_QUEUE("IN_ANOTHER_QUEUE"),
        INVALID_GUEST("INVALID_GUEST");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        PositionsConflictType(String str) {
        }

        @NotNull
        public static EnumEntries<PositionsConflictType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PositionsConflict() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    public final PositionsConflictType getConflictType() {
        return this.conflictType;
    }

    @NotNull
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    public PositionsConflict(@NotNull PositionsConflictType positionsConflictType, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(positionsConflictType, "conflictType");
        Intrinsics.checkNotNullParameter(list, RecommenderServiceConstants.GUEST_IDS);
        this.conflictType = positionsConflictType;
        this.guestIds = list;
    }

    public /* synthetic */ PositionsConflict(PositionsConflictType positionsConflictType, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? PositionsConflictType.UNKNOWN : positionsConflictType, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }
}
