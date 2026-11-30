package com.disney.wdpro.recommender.services.model.reminder;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u001c\u001d\u001eB+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/reminder/RecommenderGeniePlusPurchaseReminderSectionResponse;", "", "timeType", "Lcom/disney/wdpro/recommender/services/model/reminder/RecommenderGeniePlusPurchaseReminderSectionResponse$ReminderTimeType;", "header", "Lcom/disney/wdpro/recommender/services/model/reminder/RecommenderGeniePlusPurchaseReminderSectionResponse$ReminderHeader;", "cards", "", "Lcom/disney/wdpro/recommender/services/model/reminder/RecommenderGeniePlusPurchaseReminderSectionResponse$ReminderCard;", "<init>", "(Lcom/disney/wdpro/recommender/services/model/reminder/RecommenderGeniePlusPurchaseReminderSectionResponse$ReminderTimeType;Lcom/disney/wdpro/recommender/services/model/reminder/RecommenderGeniePlusPurchaseReminderSectionResponse$ReminderHeader;Ljava/util/List;)V", "getTimeType", "()Lcom/disney/wdpro/recommender/services/model/reminder/RecommenderGeniePlusPurchaseReminderSectionResponse$ReminderTimeType;", "getHeader", "()Lcom/disney/wdpro/recommender/services/model/reminder/RecommenderGeniePlusPurchaseReminderSectionResponse$ReminderHeader;", "getCards", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ReminderTimeType", "ReminderHeader", "ReminderCard", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class RecommenderGeniePlusPurchaseReminderSectionResponse {

    @Nullable
    private final List<ReminderCard> cards;

    @Nullable
    private final ReminderHeader header;

    @Nullable
    private final ReminderTimeType timeType;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/reminder/RecommenderGeniePlusPurchaseReminderSectionResponse$ReminderCard;", "", "displayState", "", "<init>", "(Ljava/lang/String;)V", "getDisplayState", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ReminderCard {

        @Nullable
        private final String displayState;

        public ReminderCard(@Nullable String str) {
            this.displayState = str;
        }

        public static /* synthetic */ ReminderCard copy$default(ReminderCard reminderCard, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = reminderCard.displayState;
            }
            return reminderCard.copy(str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDisplayState() {
            return this.displayState;
        }

        @NotNull
        public final ReminderCard copy(@Nullable String displayState) {
            return new ReminderCard(displayState);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReminderCard) && Intrinsics.areEqual(this.displayState, ((ReminderCard) other).displayState);
        }

        @Nullable
        public final String getDisplayState() {
            return this.displayState;
        }

        public int hashCode() {
            String str = this.displayState;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReminderCard(displayState=" + this.displayState + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/reminder/RecommenderGeniePlusPurchaseReminderSectionResponse$ReminderHeader;", "", "displayState", "", "<init>", "(Ljava/lang/String;)V", "getDisplayState", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ReminderHeader {

        @Nullable
        private final String displayState;

        public ReminderHeader(@Nullable String str) {
            this.displayState = str;
        }

        public static /* synthetic */ ReminderHeader copy$default(ReminderHeader reminderHeader, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = reminderHeader.displayState;
            }
            return reminderHeader.copy(str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDisplayState() {
            return this.displayState;
        }

        @NotNull
        public final ReminderHeader copy(@Nullable String displayState) {
            return new ReminderHeader(displayState);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReminderHeader) && Intrinsics.areEqual(this.displayState, ((ReminderHeader) other).displayState);
        }

        @Nullable
        public final String getDisplayState() {
            return this.displayState;
        }

        public int hashCode() {
            String str = this.displayState;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReminderHeader(displayState=" + this.displayState + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/reminder/RecommenderGeniePlusPurchaseReminderSectionResponse$ReminderTimeType;", "", "<init>", "(Ljava/lang/String;I)V", "PRE_ARRIVAL", "DAY_OF", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum ReminderTimeType {
        PRE_ARRIVAL,
        DAY_OF;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ReminderTimeType> getEntries() {
            return $ENTRIES;
        }
    }

    public RecommenderGeniePlusPurchaseReminderSectionResponse(@Nullable ReminderTimeType reminderTimeType, @Nullable ReminderHeader reminderHeader, @Nullable List<ReminderCard> list) {
        this.timeType = reminderTimeType;
        this.header = reminderHeader;
        this.cards = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderGeniePlusPurchaseReminderSectionResponse copy$default(RecommenderGeniePlusPurchaseReminderSectionResponse recommenderGeniePlusPurchaseReminderSectionResponse, ReminderTimeType reminderTimeType, ReminderHeader reminderHeader, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            reminderTimeType = recommenderGeniePlusPurchaseReminderSectionResponse.timeType;
        }
        if ((i & 2) != 0) {
            reminderHeader = recommenderGeniePlusPurchaseReminderSectionResponse.header;
        }
        if ((i & 4) != 0) {
            list = recommenderGeniePlusPurchaseReminderSectionResponse.cards;
        }
        return recommenderGeniePlusPurchaseReminderSectionResponse.copy(reminderTimeType, reminderHeader, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ReminderTimeType getTimeType() {
        return this.timeType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ReminderHeader getHeader() {
        return this.header;
    }

    @Nullable
    public final List<ReminderCard> component3() {
        return this.cards;
    }

    @NotNull
    public final RecommenderGeniePlusPurchaseReminderSectionResponse copy(@Nullable ReminderTimeType timeType, @Nullable ReminderHeader header, @Nullable List<ReminderCard> cards) {
        return new RecommenderGeniePlusPurchaseReminderSectionResponse(timeType, header, cards);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderGeniePlusPurchaseReminderSectionResponse)) {
            return false;
        }
        RecommenderGeniePlusPurchaseReminderSectionResponse recommenderGeniePlusPurchaseReminderSectionResponse = (RecommenderGeniePlusPurchaseReminderSectionResponse) other;
        return this.timeType == recommenderGeniePlusPurchaseReminderSectionResponse.timeType && Intrinsics.areEqual(this.header, recommenderGeniePlusPurchaseReminderSectionResponse.header) && Intrinsics.areEqual(this.cards, recommenderGeniePlusPurchaseReminderSectionResponse.cards);
    }

    @Nullable
    public final List<ReminderCard> getCards() {
        return this.cards;
    }

    @Nullable
    public final ReminderHeader getHeader() {
        return this.header;
    }

    @Nullable
    public final ReminderTimeType getTimeType() {
        return this.timeType;
    }

    public int hashCode() {
        ReminderTimeType reminderTimeType = this.timeType;
        int iHashCode = (reminderTimeType == null ? 0 : reminderTimeType.hashCode()) * 31;
        ReminderHeader reminderHeader = this.header;
        int iHashCode2 = (iHashCode + (reminderHeader == null ? 0 : reminderHeader.hashCode())) * 31;
        List<ReminderCard> list = this.cards;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecommenderGeniePlusPurchaseReminderSectionResponse(timeType=" + this.timeType + ", header=" + this.header + ", cards=" + this.cards + ")";
    }
}
